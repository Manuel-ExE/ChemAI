package com.chemai.learn.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudySessionDao {

    @Insert
    suspend fun insert(session: StudySessionEntity)

    @Query("SELECT * FROM study_sessions ORDER BY startedAt DESC")
    fun observeAll(): Flow<List<StudySessionEntity>>

    @Query("SELECT COUNT(*) FROM study_sessions")
    fun observeCount(): Flow<Int>

    @Query("SELECT COALESCE(SUM(durationMillis), 0) FROM study_sessions")
    fun observeTotalDuration(): Flow<Long>
}
