package com.chemai.learn.data.local

import kotlinx.coroutines.flow.Flow

/** Offline store for study sessions (Room-backed). */
class StudySessionRepository(private val dao: StudySessionDao) {

    val sessions: Flow<List<StudySessionEntity>> = dao.observeAll()
    val sessionCount: Flow<Int> = dao.observeCount()
    val totalDurationMillis: Flow<Long> = dao.observeTotalDuration()

    suspend fun record(startedAt: Long, durationMillis: Long) {
        if (durationMillis <= 0) return
        dao.insert(StudySessionEntity(startedAt = startedAt, durationMillis = durationMillis))
    }
}
