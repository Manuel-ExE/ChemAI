package com.chemai.learn.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * A recorded study session. Foundation entity for streak and study-time
 * analytics (built out further in the Progress stage).
 */
@Entity(tableName = "study_sessions")
data class StudySessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val startedAt: Long,
    val durationMillis: Long
)
