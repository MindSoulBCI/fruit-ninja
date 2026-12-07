package com.example.fruitninjadojo.p3b8a91c2.i18n

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.util.Locale

/** mode: "system" | "zh" | "en" */
object AppLang {
    var mode by mutableStateOf("system")
}

val isZh: Boolean
    get() = when (AppLang.mode) {
        "zh" -> true
        "en" -> false
        else -> Locale.getDefault().language == "zh"
    }

fun tr(zh: String, en: String): String = if (isZh) zh else en

private const val PREFS = "app_lang"
private const val KEY_MODE = "mode"

private fun normalize(mode: String?) = if (mode == "zh" || mode == "en") mode else "system"

fun initAppLang(context: Context) {
    AppLang.mode = normalize(context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY_MODE, "system"))
}

fun setAppLang(context: Context, mode: String) {
    val value = normalize(mode)
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY_MODE, value).apply()
    AppLang.mode = value
}

fun containsCjk(text: String): Boolean = text.any { it in '\u4e00'..'\u9fff' }
