package com.sys.aos.ui

import android.app.Activity
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import com.sys.aos.R
import com.sys.aos.core.ShortcutPinManager
import com.sys.aos.core.SystemTool
import com.sys.aos.core.ToolRegistry

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        InsetsHelper.applySystemBarPadding(findViewById(R.id.mainRoot))
        renderToolList()
        renderVersionFooter()
    }

    private fun renderToolList() {
        val container = findViewById<LinearLayout>(R.id.toolListContainer)
        container.removeAllViews()

        val tools = ToolRegistry.allTools
        val inflater = LayoutInflater.from(this)
        val gapPx = (3 * resources.displayMetrics.density).toInt()

        tools.forEachIndexed { index, tool ->
            val card = inflater.inflate(R.layout.item_tool_card, container, false)
            val tileRoot = card.findViewById<LinearLayout>(R.id.toolTileRoot)

            val bgRes = when {
                tools.size == 1 -> R.drawable.bg_tile_only
                index == 0 -> R.drawable.bg_tile_top
                index == tools.lastIndex -> R.drawable.bg_tile_bottom
                else -> R.drawable.bg_tile_middle
            }
            tileRoot.setBackgroundResource(bgRes)

            if (index < tools.lastIndex) {
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = gapPx
                }
                card.layoutParams = params
            }

            card.findViewById<ImageView>(R.id.toolIcon).setImageResource(tool.listIconRes)
            card.findViewById<TextView>(R.id.toolTitle).setText(tool.titleRes)
            card.findViewById<TextView>(R.id.toolSubtitle).setText(tool.subtitleRes)

            card.findViewById<LinearLayout>(R.id.toolMainArea).setOnClickListener {
                openToolFromHome(tool)
            }

            card.findViewById<ImageView>(R.id.btnPinShortcut).setOnClickListener {
                pinToolShortcut(tool)
            }

            container.addView(card)
        }
    }

    private fun openToolFromHome(tool: SystemTool) {
        val launched = tool.launch(this, asNewTask = false)
        if (!launched) {
            startActivity(FallbackActivity.createIntent(this, tool.id, asNewTask = false))
        }
    }

    private fun pinToolShortcut(tool: SystemTool) {
        when (ShortcutPinManager.requestPin(this, tool)) {
            ShortcutPinManager.PinResult.REQUESTED -> Unit
            ShortcutPinManager.PinResult.UNSUPPORTED -> {
                Toast.makeText(
                    this,
                    getString(R.string.pin_unsupported),
                    Toast.LENGTH_SHORT
                ).show()
            }
            ShortcutPinManager.PinResult.FAILED -> {
                Toast.makeText(
                    this,
                    getString(R.string.pin_failed),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun renderVersionFooter() {
        val versionName = try {
            val info = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0))
            } else {
                @Suppress("DEPRECATION")
                packageManager.getPackageInfo(packageName, 0)
            }
            info.versionName ?: "0.1.0"
        } catch (_: Exception) {
            "0.1.0"
        }
        findViewById<TextView>(R.id.versionFooter).text =
            getString(R.string.footer_version_format, getString(R.string.app_name), versionName)
    }
}
