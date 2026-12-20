package com.tizenemu.locale

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.util.Locale

class LocaleTagsTest {
    @Test fun mapsRegionsAndLegacyIndonesianCode() {
        assertEquals("pt", LocaleTags.normalizeTag("pt-BR"))
        assertEquals("pt", LocaleTags.normalizeTag("pt-PT"))
        assertEquals("id", LocaleTags.normalizeTag("id-ID"))
        assertEquals("id", LocaleTags.normalizeTag("in-ID"))
    }

    @Test fun chineseVariantsUseTheSingleSupportedPack() {
        listOf("zh-CN", "zh-Hans", "zh-SG", "zh-TW", "zh-HK", "zh-Hant").forEach {
            assertEquals(it, "zh-CN", LocaleTags.normalizeTag(it))
        }
    }

    @Test fun picksFirstSupportedSystemLocaleAndFallsBackToEnglish() {
        val candidates = listOf(Locale.forLanguageTag("he-IL"), Locale.forLanguageTag("de-DE"), Locale.forLanguageTag("fr-FR"))
        val match = candidates.firstNotNullOfOrNull(LocaleTags::supportedTag)
        assertEquals("de", match)
        assertNull(LocaleTags.normalizeTag("he-IL"))
    }
}
