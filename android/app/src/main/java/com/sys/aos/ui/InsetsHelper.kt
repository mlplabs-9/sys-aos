package com.sys.aos.ui

import android.view.View
import android.view.WindowInsets

object InsetsHelper {
    fun applySystemBarPadding(root: View) {
        root.setOnApplyWindowInsetsListener { view, insets ->
            val sysBars = insets.getInsets(WindowInsets.Type.systemBars())
            view.setPadding(sysBars.left, sysBars.top, sysBars.right, sysBars.bottom)
            insets
        }
        root.requestApplyInsets()
    }
}
