package com.ami.assistant.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ami.assistant.model.Reminder
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(reminder: Reminder): Long

    @Query("SELECT * FROM reminders WHERE status = 'ACTIVE' ORDER BY triggerAt ASC")
    fun getActiveReminders(): Flow<List<Reminder>>

    @Query("DELETE FROM reminders WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("UPDATE reminders SET status = 'DONE', completedAt = :completedAt WHERE id = :id")
    suspend fun markDone(id: Long, completedAt: Long)
}
