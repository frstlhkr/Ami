package com.ami.assistant.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_FIRE) return

        val id = intent.getLongExtra("id", -1)
        val at = intent.getLongExtra("at", -1)
        val kind = intent.getStringExtra("kind") ?: "MAIN"

        if (id == -1L || at == -1L) return

        // TODO: Load reminder and deliver
    }

    companion object {
        const val ACTION_FIRE = "com.ami.assistant.action.FIRE"
    }
}
