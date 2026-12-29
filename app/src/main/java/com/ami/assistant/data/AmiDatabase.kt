package com.ami.assistant.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ami.assistant.model.Reminder

@Database(entities = [Reminder::class], version = 1)
abstract class AmiDatabase : RoomDatabase() {
    abstract fun reminderDao(): ReminderDao
}
