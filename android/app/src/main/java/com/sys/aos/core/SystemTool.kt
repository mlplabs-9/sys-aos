package com.sys.aos.core

import android.content.Context

interface SystemTool {
    val id: String
    val titleRes: Int
    val shortLabelRes: Int
    val subtitleRes: Int
    val listIconRes: Int
    val shortcutIconRes: Int
    val fallbackHeadlineRes: Int
    val fallbackLeadRes: Int
    val fallbackSettingsTitleRes: Int
    val fallbackSettingsSubRes: Int
    val fallbackRetrySubRes: Int
    val fallbackPrimaryBtnRes: Int

    fun launch(context: Context, asNewTask: Boolean): Boolean
    fun openFallbackSettings(context: Context): Boolean
}
