package com.ami.assistant.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [ReminderEntity::class, HistoryEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AmiDatabase : RoomDatabase() {
    abstract fun reminders(): ReminderDao
    abstract fun history(): HistoryDao

    companion object {
        /** v2 adds voice-memo audioPath (present in the original 1.x schema). */
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE reminders ADD COLUMN audioPath TEXT")
            }
        }

        @Volatile private var INSTANCE: AmiDatabase? = null

        fun get(context: Context): AmiDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AmiDatabase::class.java,
                    "ami.db"
                ).addMigrations(MIGRATION_1_2).fallbackToDestructiveMigration().build()
                    .also { INSTANCE = it }
            }
    }
}
