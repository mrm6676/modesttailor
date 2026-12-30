package com.example.util

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.CalendarContract
import androidx.core.content.FileProvider
import java.io.File
import java.io.FileOutputStream
import java.net.URLEncoder
import java.nio.charset.StandardCharsets
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

/**
 * Generates RFC 5545 (.ics) files for Apple Calendar / iCloud / Outlook and
 * HTTPS template URLs for Google Calendar with zero calendar permissions required.
 */
object CalendarExportHelper {
    const val DEFAULT_FITTING_DURATION_MS = 45L * 60L * 1000L
    const val CACHE_SUBDIR = "calendar_exports"
    private const val ICS_MIME_TYPE = "text/calendar"
    private const val MAX_ICS_LINE_OCTETS = 75

    fun sanitizeShortId(id: String): String {
        val cleaned = id.filter { it.isLetterOrDigit() }.takeLast(6).uppercase(Locale.US)
        return cleaned.ifEmpty { "FITTING" }
    }

    fun formatUtcIcsTimestamp(epochMs: Long): String {
        val sdf = SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }
        return sdf.format(Date(epochMs))
    }

    /**
     * Escapes RFC 5545 TEXT values to prevent property or CRLF injection.
     */
    fun escapeIcsText(raw: String): String =
        raw
            .replace("\r\n", "\n")
            .replace('\r', '\n')
            .replace("\\", "\\\\")
            .replace(";", "\\;")
            .replace(",", "\\,")
            .replace("\n", "\\n")

    /**
     * Folds a content line to at most 75 UTF-8 octets per RFC 5545 section 3.1.
     */
    fun foldIcsLine(line: String): String {
        val bytes = line.toByteArray(StandardCharsets.UTF_8)
        if (bytes.size <= MAX_ICS_LINE_OCTETS) return line

        val out = StringBuilder()
        var currentBytes = 0
        var isFirstLine = true
        var i = 0
        while (i < line.length) {
            val codePoint = line.codePointAt(i)
            val charStr = String(Character.toChars(codePoint))
            val charByteLen = charStr.toByteArray(StandardCharsets.UTF_8).size
            val limit = if (isFirstLine) MAX_ICS_LINE_OCTETS else MAX_ICS_LINE_OCTETS - 1
            if (currentBytes + charByteLen > limit && currentBytes > 0) {
                out.append("\r\n ")
                currentBytes = 0
                isFirstLine = false
            }
            out.append(charStr)
            currentBytes += charByteLen
            i += Character.charCount(codePoint)
        }
        return out.toString()
    }

    fun buildEventTitle(reservation: BoutiqueReservation): String {
        val code = sanitizeShortId(reservation.id)
        return "Modest Tailor Fitting — #$code"
    }

    fun buildEventLocation(reservation: BoutiqueReservation): String =
        reservation.boutiques
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .joinToString(", ")
            .ifBlank { "Local Modest Tailor Boutique" }

    fun buildEventDescription(
        reservation: BoutiqueReservation,
        currency: AppCurrency = AppCurrency.USD
    ): String {
        val lines = mutableListOf<String>()
        lines += "Boutique garment fitting & pickup (${reservation.totalQuantity} piece(s))."
        lines += "Status: ${reservation.status.raw}"
        if (reservation.items.isNotEmpty()) {
            lines += ""
            lines += "Reserved Items:"
            reservation.items.forEach { item ->
                val alt = if (item.lineAlterationTotalUsd > 0.0) {
                    " (+${AtelierPlanningHelper.formatUsd(item.lineAlterationTotalUsd, currency)} est. tailoring)"
                } else {
                    ""
                }
                lines += "- ${item.quantity}x ${item.name} — ${AtelierPlanningHelper.formatUsd(item.lineTotalUsd, currency)}$alt"
            }
        }
        lines += ""
        lines += "Estimated Total: ${AtelierPlanningHelper.formatUsd(reservation.netTotalUsd, currency)}"
        if (reservation.appliedPromoCode.isNotBlank() && reservation.discountUsd > 0.0) {
            lines += "Promo Applied: ${reservation.appliedPromoCode} (-${AtelierPlanningHelper.formatUsd(reservation.discountUsd, currency)})"
        }
        if (reservation.pickupNotes.isNotBlank()) {
            lines += "Pickup Notes: ${reservation.pickupNotes}"
        }
        lines += ""
        lines += "No online payment charged — pay in person at the boutique."
        return lines.joinToString("\n")
    }

    /**
     * Builds a Google Calendar HTTPS template URL for a single scheduled reservation.
     * Returns null when the reservation has no valid pickup slot.
     */
    fun buildGoogleCalendarUrl(
        reservation: BoutiqueReservation,
        currency: AppCurrency = AppCurrency.USD,
        durationMs: Long = DEFAULT_FITTING_DURATION_MS
    ): String? {
        val startMs = PickupSlotHelper.sanitize(reservation.pickupSlotMs) ?: return null
        val endMs = startMs + durationMs.coerceAtLeast(15L * 60L * 1000L)
        val dates = "${formatUtcIcsTimestamp(startMs)}/${formatUtcIcsTimestamp(endMs)}"
        val title = encodeQuery(buildEventTitle(reservation))
        val details = encodeQuery(buildEventDescription(reservation, currency))
        val location = encodeQuery(buildEventLocation(reservation))
        return "https://calendar.google.com/calendar/render?action=TEMPLATE" +
            "&text=$title&dates=$dates&details=$details&location=$location"
    }

    /**
     * Builds an RFC 5545 calendar document containing one or more scheduled reservations.
     * Returns null when none of the supplied reservations have a valid pickup slot.
     */
    fun buildIcsContent(
        reservations: List<BoutiqueReservation>,
        currency: AppCurrency = AppCurrency.USD,
        nowMs: Long = System.currentTimeMillis(),
        durationMs: Long = DEFAULT_FITTING_DURATION_MS
    ): String? {
        val scheduled = reservations.mapNotNull { res ->
            val startMs = PickupSlotHelper.sanitize(res.pickupSlotMs) ?: return@mapNotNull null
            res to startMs
        }
        if (scheduled.isEmpty()) return null

        val safeDurationMs = durationMs.coerceAtLeast(15L * 60L * 1000L)
        val dtStamp = formatUtcIcsTimestamp(nowMs)
        val lines = mutableListOf(
            "BEGIN:VCALENDAR",
            "VERSION:2.0",
            "PRODID:-//Modest Tailor//Boutique Fitting Export//EN",
            "CALSCALE:GREGORIAN",
            "METHOD:PUBLISH",
            "X-WR-CALNAME:${escapeIcsText("Modest Tailor Fittings")}"
        )

        scheduled.forEach { (reservation, startMs) ->
            val endMs = startMs + safeDurationMs
            val safeUidPart = reservation.id
                .filter { it.isLetterOrDigit() || it == '_' || it == '-' }
                .take(80)
                .ifEmpty { sanitizeShortId(reservation.id) }
            lines += "BEGIN:VEVENT"
            lines += "UID:modest-tailor-$safeUidPart@modesttailor.app"
            lines += "DTSTAMP:$dtStamp"
            lines += "DTSTART:${formatUtcIcsTimestamp(startMs)}"
            lines += "DTEND:${formatUtcIcsTimestamp(endMs)}"
            lines += "SUMMARY:${escapeIcsText(buildEventTitle(reservation))}"
            lines += "LOCATION:${escapeIcsText(buildEventLocation(reservation))}"
            lines += "DESCRIPTION:${escapeIcsText(buildEventDescription(reservation, currency))}"
            lines += "STATUS:${if (reservation.status == ReservationStatus.CANCELLED) "CANCELLED" else "CONFIRMED"}"
            lines += "BEGIN:VALARM"
            lines += "ACTION:DISPLAY"
            lines += "DESCRIPTION:${escapeIcsText("Reminder: Boutique fitting tomorrow")}"
            lines += "TRIGGER:-P1D"
            lines += "END:VALARM"
            lines += "BEGIN:VALARM"
            lines += "ACTION:DISPLAY"
            lines += "DESCRIPTION:${escapeIcsText("Reminder: Boutique fitting in 2 hours")}"
            lines += "TRIGGER:-PT2H"
            lines += "END:VALARM"
            lines += "END:VEVENT"
        }

        lines += "END:VCALENDAR"
        return lines.joinToString("\r\n") { foldIcsLine(it) } + "\r\n"
    }

    fun writeIcsToCache(
        context: Context,
        reservations: List<BoutiqueReservation>,
        currency: AppCurrency = AppCurrency.USD
    ): Uri? {
        val icsContent = buildIcsContent(reservations, currency) ?: return null
        val exportDir = File(context.cacheDir, CACHE_SUBDIR).apply { mkdirs() }
        exportDir.listFiles()?.forEach { oldFile ->
            if (System.currentTimeMillis() - oldFile.lastModified() > 3_600_000L) {
                oldFile.delete()
            }
        }
        val fileName = if (reservations.size == 1) {
            "modest_tailor_fitting_${sanitizeShortId(reservations.first().id).lowercase(Locale.US)}.ics"
        } else {
            "modest_tailor_fittings_${System.currentTimeMillis()}.ics"
        }
        val outFile = File(exportDir, fileName)
        FileOutputStream(outFile).use { stream ->
            stream.write(icsContent.toByteArray(StandardCharsets.UTF_8))
        }
        return FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            outFile
        )
    }

    fun openGoogleCalendar(
        context: Context,
        reservation: BoutiqueReservation,
        currency: AppCurrency = AppCurrency.USD
    ): Boolean {
        val url = buildGoogleCalendarUrl(reservation, currency) ?: return false
        return runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
                if (context !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }

    fun openDeviceCalendarInsert(
        context: Context,
        reservation: BoutiqueReservation,
        currency: AppCurrency = AppCurrency.USD,
        durationMs: Long = DEFAULT_FITTING_DURATION_MS
    ): Boolean {
        val startMs = PickupSlotHelper.sanitize(reservation.pickupSlotMs) ?: return false
        val endMs = startMs + durationMs.coerceAtLeast(15L * 60L * 1000L)
        return runCatching {
            val intent = Intent(Intent.ACTION_INSERT).apply {
                data = CalendarContract.Events.CONTENT_URI
                putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, startMs)
                putExtra(CalendarContract.EXTRA_EVENT_END_TIME, endMs)
                putExtra(CalendarContract.Events.TITLE, buildEventTitle(reservation))
                putExtra(CalendarContract.Events.EVENT_LOCATION, buildEventLocation(reservation))
                putExtra(CalendarContract.Events.DESCRIPTION, buildEventDescription(reservation, currency))
                if (context !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        }.getOrDefault(false)
    }

    fun shareIcsFile(
        context: Context,
        reservations: List<BoutiqueReservation>,
        currency: AppCurrency = AppCurrency.USD,
        chooserTitle: String = "Export Calendar Invite (.ics)"
    ): Boolean {
        return runCatching {
            val uri = writeIcsToCache(context, reservations, currency) ?: return false
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = ICS_MIME_TYPE
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(
                    Intent.EXTRA_SUBJECT,
                    if (reservations.size == 1) {
                        buildEventTitle(reservations.first())
                    } else {
                        "Modest Tailor Boutique Fittings"
                    }
                )
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            val chooser = Intent.createChooser(sendIntent, chooserTitle).apply {
                if (context !is Activity) addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(chooser)
            true
        }.getOrDefault(false)
    }

    private fun encodeQuery(value: String): String =
        URLEncoder.encode(value, StandardCharsets.UTF_8.name()).replace("+", "%20")
}
