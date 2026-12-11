package com.sys.aos.core

import com.sys.aos.tools.NotificationHistoryTool

object ToolRegistry {

    val allTools: List<SystemTool> = listOf(
        NotificationHistoryTool
        // Future user-approved system tools plug in here (1 line each)
    )

    fun findById(id: String?): SystemTool? {
        if (id.isNullOrBlank()) return null
        return allTools.firstOrNull { it.id == id }
    }
}
