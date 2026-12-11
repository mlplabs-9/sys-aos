package com.sys.aos.ui

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.sys.aos.R
import com.sys.aos.core.ToolRegistry

class FallbackActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fallback)

        InsetsHelper.applySystemBarPadding(findViewById(R.id.fallbackRoot))

        val toolId = intent?.getStringExtra(EXTRA_TOOL_ID)
        val tool = ToolRegistry.findById(toolId) ?: ToolRegistry.allTools.first()

        findViewById<ImageView>(R.id.fallbackIcon).setImageResource(tool.listIconRes)
        findViewById<TextView>(R.id.fallbackHeadline).setText(tool.fallbackHeadlineRes)
        findViewById<TextView>(R.id.fallbackLead).setText(tool.fallbackLeadRes)
        findViewById<TextView>(R.id.fallbackSettingsTitle).setText(tool.fallbackSettingsTitleRes)
        findViewById<TextView>(R.id.fallbackSettingsSub).setText(tool.fallbackSettingsSubRes)
        findViewById<TextView>(R.id.fallbackRetrySub).setText(tool.fallbackRetrySubRes)
        findViewById<TextView>(R.id.btnOpenSettings).setText(tool.fallbackPrimaryBtnRes)

        val openSettingsAction = View.OnClickListener {
            if (!tool.openFallbackSettings(this)) {
                Toast.makeText(
                    this,
                    getString(R.string.fallback_settings_open_error),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val retryAction = View.OnClickListener {
            if (tool.launch(this, asNewTask = false)) {
                finish()
            } else {
                Toast.makeText(
                    this,
                    getString(R.string.fallback_retry_failed),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        findViewById<View>(R.id.tileOpenSettings).setOnClickListener(openSettingsAction)
        findViewById<View>(R.id.btnOpenSettings).setOnClickListener(openSettingsAction)
        findViewById<View>(R.id.tileRetryLaunch).setOnClickListener(retryAction)
        findViewById<View>(R.id.btnTryAgain).setOnClickListener(retryAction)
    }

    companion object {
        private const val EXTRA_TOOL_ID = "com.sys.aos.extra.FALLBACK_TOOL_ID"

        fun createIntent(context: Context, toolId: String, asNewTask: Boolean): Intent {
            return Intent(context, FallbackActivity::class.java).apply {
                putExtra(EXTRA_TOOL_ID, toolId)
                if (asNewTask) {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            }
        }
    }
}
