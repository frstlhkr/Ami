package com.ami.assistant.system

import android.content.Context
import com.ami.assistant.data.AmiDatabase
import com.ami.assistant.data.AmiSettings
import com.ami.assistant.data.ReminderRepository

/** Manual dependency container (no framework) — built once in [com.ami.assistant.AmiApp]. */
class AmiServices(
    val context: Context,
    val db: AmiDatabase,
    val settings: AmiSettings
) {
    val alarms: AlarmScheduler = AlarmScheduler(context)
    val repository: ReminderRepository = ReminderRepository(db, alarms, context, settings)
}
