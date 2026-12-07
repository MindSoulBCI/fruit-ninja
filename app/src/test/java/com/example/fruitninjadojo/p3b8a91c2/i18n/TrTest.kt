package com.example.fruitninjadojo.p3b8a91c2.i18n

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.util.Locale

class TrTest {
    private lateinit var savedLocale: Locale

    @Before fun save() { savedLocale = Locale.getDefault() }
    @After fun restore() { Locale.setDefault(savedLocale); AppLang.mode = "system" }

    @Test fun englishModeReturnsEnglish() {
        AppLang.mode = "en"
        assertFalse(isZh)
        assertEquals("Restart", tr("重新开始", "Restart"))
    }

    @Test fun chineseModeReturnsChinese() {
        AppLang.mode = "zh"
        assertTrue(isZh)
        assertEquals("重新开始", tr("重新开始", "Restart"))
    }

    @Test fun systemModeFollowsLocale() {
        AppLang.mode = "system"
        Locale.setDefault(Locale.SIMPLIFIED_CHINESE)
        assertEquals("重新开始", tr("重新开始", "Restart"))
        Locale.setDefault(Locale.US)
        assertEquals("Restart", tr("重新开始", "Restart"))
        Locale.setDefault(Locale.JAPANESE)
        assertEquals("Restart", tr("重新开始", "Restart"))
    }

    @Test fun cjkDetection() {
        assertTrue(containsCjk("邮箱已存在"))
        assertFalse(containsCjk("Email exists"))
    }
}
