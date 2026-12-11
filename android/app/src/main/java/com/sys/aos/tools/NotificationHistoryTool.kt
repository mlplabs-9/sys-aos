package com.sys.aos.tools

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.provider.Settings
import com.sys.aos.R
import com.sys.aos.core.IntentRunner
import com.sys.aos.core.SystemTool

object NotificationHistoryTool : SystemTool {

    override val id: String = "notification_history"
    override val titleRes: Int = R.string.tool_notif_history_title
    override val shortLabelRes: Int = R.string.tool_notif_history_short
    override val subtitleRes: Int = R.string.tool_notif_history_sub
    override val listIconRes: Int = R.drawable.ic_tool_notif_history
    override val shortcutIconRes: Int = R.mipmap.ic_shortcut_notif_history
    override val fallbackHeadlineRes: Int = R.string.tool_notif_history_fb_headline
    override val fallbackLeadRes: Int = R.string.tool_notif_history_fb_lead
    override val fallbackSettingsTitleRes: Int = R.string.tool_notif_history_fb_settings_title
    override val fallbackSettingsSubRes: Int = R.string.tool_notif_history_fb_settings_sub
    override val fallbackRetrySubRes: Int = R.string.tool_notif_history_fb_retry_sub
    override val fallbackPrimaryBtnRes: Int = R.string.tool_notif_history_fb_btn_settings

    private const val ACTION_NOTIFICATION_HISTORY = "android.settings.NOTIFICATION_HISTORY"
    private const val ACTION_NOTIFICATION_SETTINGS = "android.settings.NOTIFICATION_SETTINGS"
    private const val PKG_AOSP_SETTINGS = "com.android.settings"
    private const val PKG_SAMSUNG_SETTINGS = "com.samsung.android.settings"

    override fun launch(context: Context, asNewTask: Boolean): Boolean {
        val candidates = listOf(
            // 1. Official Android Notification History action (Android 11-16)
            Intent(ACTION_NOTIFICATION_HISTORY),
            // 2. Direct AOSP / Pixel / HyperOS / Moto NotificationHistoryActivity
            Intent(Intent.ACTION_MAIN).apply {
                component = ComponentName(
                    PKG_AOSP_SETTINGS,
                    "com.android.settings.notification.history.NotificationHistoryActivity"
                )
            },
            // 3. Alternate Settings activity alias used by some OEM skins
            Intent(Intent.ACTION_MAIN).apply {
                component = ComponentName(
                    PKG_AOSP_SETTINGS,
                    "com.android.settings.Settings\$NotificationHistoryActivity"
                )
            },
            // 4. Samsung One UI specific fallback component
            Intent(Intent.ACTION_MAIN).apply {
                component = ComponentName(
                    PKG_SAMSUNG_SETTINGS,
                    "com.samsung.android.settings.notification.NotificationHistoryActivity"
                )
            }
        )
        return IntentRunner.tryLaunch(context, candidates, asNewTask)
    }

    override fun openFallbackSettings(context: Context): Boolean {
        val settingsIntents = listOf(
            Intent(ACTION_NOTIFICATION_SETTINGS),
            Intent(Intent.ACTION_MAIN).apply {
                component = ComponentName(
                    PKG_AOSP_SETTINGS,
                    "com.android.settings.Settings\$ConfigureNotificationSettingsActivity"
                )
            },
            Intent(Settings.ACTION_SETTINGS)
        )
        return IntentRunner.tryLaunch(context, settingsIntents, asNewTask = true)
    }
}
