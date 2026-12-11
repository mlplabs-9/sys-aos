package com.sys.aos.core

import android.content.Context
import android.content.pm.ShortcutInfo
import android.content.pm.ShortcutManager
import android.graphics.drawable.Icon
import com.sys.aos.ui.ShortcutLaunchActivity

object ShortcutPinManager {

    enum class PinResult {
        REQUESTED,
        UNSUPPORTED,
        FAILED
    }

    fun requestPin(context: Context, tool: SystemTool): PinResult {
        val shortcutManager = context.getSystemService(ShortcutManager::class.java)
            ?: return PinResult.UNSUPPORTED

        if (!shortcutManager.isRequestPinShortcutSupported) {
            return PinResult.UNSUPPORTED
        }

        return try {
            val shortcutInfo = ShortcutInfo.Builder(context, "sys_aos_tool_${tool.id}")
                .setShortLabel(context.getString(tool.shortLabelRes))
                .setLongLabel(context.getString(tool.titleRes))
                .setIcon(Icon.createWithResource(context, tool.shortcutIconRes))
                .setIntent(ShortcutLaunchActivity.createShortcutIntent(context, tool.id))
                .build()

            if (shortcutManager.requestPinShortcut(shortcutInfo, null)) {
                PinResult.REQUESTED
            } else {
                PinResult.FAILED
            }
        } catch (_: Exception) {
            PinResult.FAILED
        }
    }
}
