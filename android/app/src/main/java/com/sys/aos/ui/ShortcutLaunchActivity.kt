package com.sys.aos.ui

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import com.sys.aos.core.ToolRegistry

class ShortcutLaunchActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val toolId = intent?.getStringExtra(EXTRA_TOOL_ID)
        val tool = ToolRegistry.findById(toolId)

        if (tool != null) {
            val launched = tool.launch(this, asNewTask = true)
            if (!launched) {
                startActivity(FallbackActivity.createIntent(this, tool.id, asNewTask = true))
            }
        }

        finish()
        disableCloseTransition()
    }

    private fun disableCloseTransition() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(OVERRIDE_TRANSITION_CLOSE, 0, 0)
        } else {
            @Suppress("DEPRECATION")
            overridePendingTransition(0, 0)
        }
    }

    companion object {
        const val ACTION_LAUNCH_TOOL = "com.sys.aos.action.LAUNCH_TOOL"
        const val EXTRA_TOOL_ID = "com.sys.aos.extra.TOOL_ID"

        fun createShortcutIntent(context: Context, toolId: String): Intent {
            return Intent(context, ShortcutLaunchActivity::class.java).apply {
                action = ACTION_LAUNCH_TOOL
                putExtra(EXTRA_TOOL_ID, toolId)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            }
        }
    }
}
