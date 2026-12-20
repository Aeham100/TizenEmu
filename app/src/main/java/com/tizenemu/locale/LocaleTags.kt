package com.tizenemu.locale

import java.util.Locale

/** Maps system and manual locale tags to the languages packaged by this app. */
internal object LocaleTags {
    private val directTags = setOf("en", "ru", "uk", "de", "fr", "es", "it", "pl", "tr", "ar", "fa", "hi", "id", "vi", "ja", "ko")

    fun supportedTag(locale: Locale): String? = when (locale.language.lowercase(Locale.ROOT)) {
        "in", "id" -> "id"
        "pt" -> "pt"
        "zh" -> "zh-CN"
        in directTags -> locale.language.lowercase(Locale.ROOT)
        else -> null
    }

    fun normalizeTag(tag: String): String? = supportedTag(Locale.forLanguageTag(tag))
}
