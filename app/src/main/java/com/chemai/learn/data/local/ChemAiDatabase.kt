package com.chemai.learn.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [StudySessionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ChemAiDatabase : RoomDatabase() {

    abstract fun studySessionDao(): StudySessionDao

    companion object {
        fun build(context: Context): ChemAiDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                ChemAiDatabase::class.java,
                "chemai.db"
            ).build()
    }
}
