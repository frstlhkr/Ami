package com.ami.assistant.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ReminderEntity::class, HistoryEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AmiDatabase : RoomDatabase() {
    abstract fun reminders(): ReminderDao
    abstract fun history(): HistoryDao

    companion object {
        @Volatile private var INSTANCE: AmiDatabase? = null

        fun get(context: Context): AmiDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AmiDatabase::class.java,
                    "ami.db"
                ).fallbackToDestructiveMigration(dropAllTables = true).build()
                    .also { INSTANCE = it }
            }
    }
}
