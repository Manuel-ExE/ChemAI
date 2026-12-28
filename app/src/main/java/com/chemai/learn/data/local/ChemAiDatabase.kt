package com.chemai.learn.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        StudySessionEntity::class,
        LessonProgressEntity::class,
        FlashcardStateEntity::class,
        ReviewLogEntity::class,
        QuizAttemptEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class ChemAiDatabase : RoomDatabase() {

    abstract fun studySessionDao(): StudySessionDao

    abstract fun learningDao(): LearningDao

    companion object {

        /**
         * v1 → v2 adds the four offline learning tables (lesson progress,
         * flashcard scheduling, review history, quiz attempts). The existing
         * study-session data is preserved; only new tables are created.
         */
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `lesson_progress` (" +
                        "`topicId` TEXT NOT NULL, `completed` INTEGER NOT NULL, " +
                        "`lastViewedAt` INTEGER NOT NULL, PRIMARY KEY(`topicId`))"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `flashcard_state` (" +
                        "`cardId` TEXT NOT NULL, `topicId` TEXT NOT NULL, `front` TEXT NOT NULL, " +
                        "`back` TEXT NOT NULL, `repetitions` INTEGER NOT NULL, `intervalDays` INTEGER NOT NULL, " +
                        "`easeMilli` INTEGER NOT NULL, `dueEpochDay` INTEGER NOT NULL, `lapses` INTEGER NOT NULL, " +
                        "PRIMARY KEY(`cardId`))"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `review_log` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `cardId` TEXT NOT NULL, " +
                        "`topicId` TEXT NOT NULL, `rating` TEXT NOT NULL, `reviewedAt` INTEGER NOT NULL, " +
                        "`epochDay` INTEGER NOT NULL, `previousIntervalDays` INTEGER NOT NULL, " +
                        "`newIntervalDays` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `quiz_attempt` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `topicId` TEXT NOT NULL, " +
                        "`correct` INTEGER NOT NULL, `total` INTEGER NOT NULL, `answeredAt` INTEGER NOT NULL, " +
                        "`epochDay` INTEGER NOT NULL)"
                )
            }
        }

        fun build(context: Context): ChemAiDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                ChemAiDatabase::class.java,
                "chemai.db"
            )
                .addMigrations(MIGRATION_1_2)
                .build()
    }
}
