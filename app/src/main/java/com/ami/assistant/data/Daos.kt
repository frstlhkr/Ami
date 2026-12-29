package com.ami.assistant.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ReminderDao {
    @Query("SELECT * FROM reminders WHERE status='ACTIVE' ORDER BY COALESCE(snoozeUntil, triggerAt) ASC")
    fun observeActive(): Flow<List<ReminderEntity>>

    @Query("SELECT * FROM reminders WHERE status='FIRED' ORDER BY lastFiredAt DESC")
    fun observeFired(): Flow<List<ReminderEntity>>

    @Query("SELECT * FROM reminders ORDER BY createdAt ASC")
    fun observeAll(): Flow<List<ReminderEntity>>

    @Query("SELECT * FROM reminders WHERE status='ACTIVE' ORDER BY createdAt DESC, id DESC LIMIT 1")
    suspend fun lastActive(): ReminderEntity?

    @Query("SELECT * FROM reminders WHERE id=:id")
    suspend fun byId(id: Long): ReminderEntity?

    @Query("SELECT * FROM reminders WHERE status='ACTIVE'")
    suspend fun activeOnce(): List<ReminderEntity>

    @Query("SELECT * FROM reminders ORDER BY createdAt ASC")
    suspend fun allOnce(): List<ReminderEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(r: ReminderEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<ReminderEntity>): List<Long>

    @Update
    suspend fun update(r: ReminderEntity)

    @Query("DELETE FROM reminders WHERE id=:id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM reminders")
    suspend fun deleteAll()
}

@Dao
interface HistoryDao {
    @Query("SELECT * FROM history ORDER BY eventAt DESC LIMIT 1000")
    fun observeRecent(): Flow<List<HistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(h: HistoryEntity): Long

    @Query("DELETE FROM history")
    suspend fun deleteAll()

    @Query("DELETE FROM history WHERE id IN (SELECT id FROM history ORDER BY eventAt ASC LIMIT 1)")
    suspend fun trimOldest()
}
