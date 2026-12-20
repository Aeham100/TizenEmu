package com.tizenemu.locale

import android.content.Context
import android.content.res.Resources
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import java.util.Locale

/** Handles automatic system language selection and persisted per-app language overrides. */
class AppLocaleController(context: Context) {
    private val preferences = context.applicationContext.getSharedPreferences("locale", Context.MODE_PRIVATE)

    fun selectedTag(): String? = preferences.getString(KEY_LANGUAGE, null)

    fun systemChoice(locales: List<Locale> = systemLocales()): LanguageChoice {
        val selected = locales.firstNotNullOfOrNull(::supportedTag)
        val tag = selected ?: "en"
        return LanguageChoice(tag, displayName(tag), automatic = true)
    }

    fun choose(tag: String?) {
        val normalized = if (tag == null || tag.equals("system", true) || tag.equals("auto", true)) null
        else normalizeTag(tag) ?: throw IllegalArgumentException("Unsupported application language.")
        require(normalized == null || normalized in supportedTags) { "Unsupported application language." }
        preferences.edit().also { editor ->
            if (normalized == null) editor.remove(KEY_LANGUAGE) else editor.putString(KEY_LANGUAGE, normalized)
        }.apply()
        AppCompatDelegate.setApplicationLocales(
            if (normalized == null) LocaleListCompat.getEmptyLocaleList()
            else LocaleListCompat.forLanguageTags(normalized)
        )
    }

    fun applySavedChoice() {
        val saved = selectedTag()
        AppCompatDelegate.setApplicationLocales(
            if (saved == null) LocaleListCompat.getEmptyLocaleList()
            else LocaleListCompat.forLanguageTags(saved)
        )
    }

    fun languageOptions(): List<LanguageChoice> = buildList {
        add(LanguageChoice(null, "System default (Automatic)", automatic = true))
        supportedTags.forEach { add(LanguageChoice(it, displayName(it), automatic = false)) }
    }

    private fun systemLocales(): List<Locale> = buildList {
        val list = Resources.getSystem().configuration.locales
        for (i in 0 until list.size()) add(list[i])
        if (isEmpty()) add(Locale.getDefault())
    }

    private fun supportedTag(locale: Locale): String? {
        val language = locale.language.lowercase(Locale.ROOT)
        val script = locale.script.lowercase(Locale.ROOT)
        return when {
            language == "in" -> "id"
            language == "pt" -> "pt"
            language == "zh" -> "zh-CN"
            language in directTags -> language
            script == "hans" && language == "zh" -> "zh-CN"
            else -> null
        }
    }

    private fun normalizeTag(raw: String): String? {
        if (raw.equals("system", true) || raw.equals("auto", true)) return null
        val locale = Locale.forLanguageTag(raw)
        return supportedTag(locale)
    }

    private fun displayName(tag: String): String = when (tag) {
        "en" -> "English"
        "ru" -> "Русский"
        "uk" -> "Українська"
        "de" -> "Deutsch"
        "fr" -> "Français"
        "es" -> "Español"
        "pt" -> "Português"
        "it" -> "Italiano"
        "pl" -> "Polski"
        "tr" -> "Türkçe"
        "ar" -> "العربية"
        "fa" -> "فارسی"
        "hi" -> "हिन्दी"
        "id" -> "Indonesia"
        "vi" -> "Tiếng Việt"
        "zh-CN" -> "简体中文"
        "ja" -> "日本語"
        "ko" -> "한국어"
        else -> tag
    }

    data class LanguageChoice(val tag: String?, val label: String, val automatic: Boolean)

    companion object {
        private const val KEY_LANGUAGE = "manualLanguageTag"
        val supportedTags = listOf("en", "ru", "uk", "de", "fr", "es", "pt", "it", "pl", "tr", "ar", "fa", "hi", "id", "vi", "zh-CN", "ja", "ko")
        private val directTags = setOf("en", "ru", "uk", "de", "fr", "es", "it", "pl", "tr", "ar", "fa", "hi", "id", "vi", "ja", "ko")
    }
}
