package com.sys.aos.core

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent

object IntentRunner {

    fun tryLaunch(context: Context, intents: List<Intent>, asNewTask: Boolean): Boolean {
        for (intent in intents) {
            if (asNewTask) {
                intent.addFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED
                )
            }
            if (tryStart(context, intent)) {
                return true
            }
        }
        return false
    }

    private fun tryStart(context: Context, intent: Intent): Boolean {
        return try {
            context.startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            false
        } catch (_: SecurityException) {
            false
        } catch (_: Exception) {
            false
        }
    }
}
