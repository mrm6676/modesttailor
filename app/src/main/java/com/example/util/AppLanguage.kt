package com.example.util

import android.content.Context
import android.content.ContextWrapper
import android.content.res.AssetManager
import android.content.res.Configuration
import android.content.res.Resources
import android.os.LocaleList
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import java.util.Locale

enum class AppLanguage(
    val tag: String,
    val nativeName: String,
    val englishName: String,
    val shortCode: String,
    val isRtl: Boolean
) {
    ENGLISH("en", "English", "English", "EN", false),
    ARABIC("ar", "العربية", "Arabic", "AR", true),
    FRENCH("fr", "Français", "French", "FR", false),
    TURKISH("tr", "Türkçe", "Turkish", "TR", false),
    URDU("ur", "اردو", "Urdu", "UR", true);

    val layoutDirection: LayoutDirection
        get() = if (isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

    val locale: Locale
        get() = Locale.forLanguageTag(tag)

    companion object {
        fun fromTag(raw: String?): AppLanguage {
            val normalized = raw?.trim()?.lowercase(Locale.ROOT).orEmpty()
            return entries.firstOrNull { normalized == it.tag || normalized.startsWith("${it.tag}-") }
                ?: ENGLISH
        }
    }
}

interface AppLanguageStore {
    fun load(): AppLanguage
    fun save(language: AppLanguage)
}

class SharedPreferencesAppLanguageStore(context: Context) : AppLanguageStore {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    override fun load(): AppLanguage {
        val stored = prefs.getString(KEY_LANGUAGE_TAG, null)
        return AppLanguage.fromTag(stored)
    }

    override fun save(language: AppLanguage) {
        prefs.edit().putString(KEY_LANGUAGE_TAG, language.tag).apply()
    }

    private companion object {
        const val PREFS_NAME = "modest_tailor_language_prefs"
        const val KEY_LANGUAGE_TAG = "app_language_tag"
    }
}

class InMemoryAppLanguageStore(
    initial: AppLanguage = AppLanguage.ENGLISH
) : AppLanguageStore {
    private var current: AppLanguage = initial

    override fun load(): AppLanguage = current

    override fun save(language: AppLanguage) {
        current = language
    }
}

class AppLanguageController(
    val currentLanguage: AppLanguage,
    val onSelectLanguage: (AppLanguage) -> Unit
)

val LocalAppLanguage = compositionLocalOf {
    AppLanguageController(AppLanguage.ENGLISH) {}
}

/**
 * ContextWrapper that overrides resources and assets using a locale-configured Context
 * while preserving the underlying Activity chain so CredentialManager and Activity APIs
 * continue to resolve the real Activity via ContextWrapper unwrapping.
 */
private class LocalizedContextWrapper(
    base: Context,
    private val localizedResources: Resources
) : ContextWrapper(base) {
    override fun getResources(): Resources = localizedResources
    override fun getAssets(): AssetManager = localizedResources.assets
}

fun Context.createLocalizedContext(language: AppLanguage): Pair<Configuration, Context> {
    val locale = language.locale
    val localizedConfig = Configuration(resources.configuration).apply {
        setLocale(locale)
        setLocales(LocaleList(locale))
        setLayoutDirection(locale)
    }
    val configContext = createConfigurationContext(localizedConfig)
    val wrapped = LocalizedContextWrapper(this, configContext.resources)
    return localizedConfig to wrapped
}

@Composable
fun AppLanguageProvider(
    store: AppLanguageStore? = null,
    content: @Composable () -> Unit
) {
    val baseContext = LocalContext.current
    val resolvedStore = remember(baseContext, store) {
        store ?: SharedPreferencesAppLanguageStore(baseContext)
    }
    var currentLanguage by remember(resolvedStore) {
        mutableStateOf(resolvedStore.load())
    }

    LaunchedEffect(currentLanguage) {
        Locale.setDefault(currentLanguage.locale)
    }

    val (localizedConfig, localizedContext) = remember(baseContext, currentLanguage) {
        baseContext.createLocalizedContext(currentLanguage)
    }

    val controller = remember(currentLanguage, resolvedStore) {
        AppLanguageController(
            currentLanguage = currentLanguage,
            onSelectLanguage = { next ->
                if (next != currentLanguage) {
                    resolvedStore.save(next)
                    Locale.setDefault(next.locale)
                    currentLanguage = next
                }
            }
        )
    }

    CompositionLocalProvider(
        LocalAppLanguage provides controller,
        LocalConfiguration provides localizedConfig,
        LocalContext provides localizedContext,
        LocalLayoutDirection provides currentLanguage.layoutDirection
    ) {
        content()
    }
}
