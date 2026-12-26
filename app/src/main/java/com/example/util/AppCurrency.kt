package com.example.util

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

/**
 * Supported display currencies for Modest Tailor.
 * Stored budgets and prices remain in USD internally (preserving cloud schema compatibility)
 * and are converted at display time using built-in approximate exchange rates so currency
 * switching works instantly and offline.
 */
enum class AppCurrency(
    val code: String,
    val symbol: String,
    val displayName: String,
    val rateFromUsd: Double
) {
    USD("USD", "$", "US Dollar", 1.0),
    EUR("EUR", "€", "Euro", 0.92),
    GBP("GBP", "£", "British Pound", 0.79),
    AED("AED", "AED ", "UAE Dirham", 3.67),
    SAR("SAR", "SAR ", "Saudi Riyal", 3.75),
    TRY("TRY", "₺", "Turkish Lira", 34.0),
    CAD("CAD", "CA$", "Canadian Dollar", 1.38),
    PKR("PKR", "PKR ", "Pakistani Rupee", 278.0),
    MYR("MYR", "RM ", "Malaysian Ringgit", 4.45);

    fun convertFromUsd(amountUsd: Double): Double {
        val safe = if (amountUsd.isNaN() || amountUsd.isInfinite()) 0.0 else amountUsd
        return safe * rateFromUsd
    }

    fun formatFromUsd(amountUsd: Double): String {
        return formatConverted(convertFromUsd(amountUsd))
    }

    fun formatConverted(convertedAmount: Double): String {
        val safe = if (convertedAmount.isNaN() || convertedAmount.isInfinite()) 0.0 else convertedAmount
        val isNegative = safe < -0.005
        val absVal = abs(safe)
        val rounded = absVal.roundToInt().toDouble()
        val hasFraction = abs(absVal - rounded) >= 0.005 && absVal < 100.0
        val numberStr = if (hasFraction) {
            String.format(Locale.US, "%.2f", absVal)
        } else {
            val nf = NumberFormat.getIntegerInstance(Locale.US).apply {
                isGroupingUsed = true
            }
            nf.format(absVal.roundToInt())
        }
        return if (isNegative) "-$symbol$numberStr" else "$symbol$numberStr"
    }

    fun rateHint(): String {
        if (this == USD) return "Base currency (1 USD)"
        val rateText = if (rateFromUsd >= 10.0) {
            String.format(Locale.US, "%.1f", rateFromUsd)
        } else {
            String.format(Locale.US, "%.2f", rateFromUsd)
        }
        return "~$rateText $code per USD"
    }

    companion object {
        fun fromCode(raw: String?): AppCurrency {
            val normalized = raw?.trim()?.uppercase(Locale.ROOT).orEmpty()
            return entries.firstOrNull { it.code == normalized } ?: USD
        }
    }
}

interface AppCurrencyStore {
    fun load(): AppCurrency
    fun save(currency: AppCurrency)
}

class SharedPreferencesAppCurrencyStore(context: Context) : AppCurrencyStore {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun load(): AppCurrency {
        val stored = prefs.getString(KEY_CURRENCY_CODE, null)
        return AppCurrency.fromCode(stored)
    }

    override fun save(currency: AppCurrency) {
        prefs.edit().putString(KEY_CURRENCY_CODE, currency.code).apply()
    }

    private companion object {
        const val PREFS_NAME = "modest_tailor_currency_prefs"
        const val KEY_CURRENCY_CODE = "app_currency_code"
    }
}

class InMemoryAppCurrencyStore(
    initial: AppCurrency = AppCurrency.USD
) : AppCurrencyStore {
    private var current: AppCurrency = initial

    override fun load(): AppCurrency = current

    override fun save(currency: AppCurrency) {
        current = currency
    }
}

class AppCurrencyController(
    val currentCurrency: AppCurrency,
    val onSelectCurrency: (AppCurrency) -> Unit
)

val LocalAppCurrency = compositionLocalOf {
    AppCurrencyController(AppCurrency.USD) {}
}

@Composable
fun AppCurrencyProvider(
    store: AppCurrencyStore? = null,
    content: @Composable () -> Unit
) {
    val baseContext = LocalContext.current
    val resolvedStore = remember(baseContext, store) {
        store ?: SharedPreferencesAppCurrencyStore(baseContext)
    }
    var currentCurrency by remember(resolvedStore) {
        mutableStateOf(resolvedStore.load())
    }

    val controller = remember(currentCurrency, resolvedStore) {
        AppCurrencyController(
            currentCurrency = currentCurrency,
            onSelectCurrency = { next ->
                if (next != currentCurrency) {
                    resolvedStore.save(next)
                    currentCurrency = next
                }
            }
        )
    }

    CompositionLocalProvider(LocalAppCurrency provides controller) {
        content()
    }
}
