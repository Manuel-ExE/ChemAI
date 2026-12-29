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
        QuizAttemptEntity::class,
        BookmarkEntity::class,
        WrongAnswerEntity::class,
        ExamAttemptEntity::class
    ],
    version = 4,
    exportSchema = true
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

        /**
         * v2 → v3 adds the Stage 5 examination tables (bookmarks, recorded wrong
         * answers and exam-simulator attempts). All existing data is preserved;
         * only the new tables are created.
         */
        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `bookmark` (" +
                        "`questionId` TEXT NOT NULL, `topicId` TEXT NOT NULL, `addedAt` INTEGER NOT NULL, " +
                        "PRIMARY KEY(`questionId`))"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `wrong_answer` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `questionId` TEXT NOT NULL, " +
                        "`topicId` TEXT NOT NULL, `chosenIndex` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, " +
                        "`epochDay` INTEGER NOT NULL)"
                )
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `exam_attempt` (" +
                        "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `board` TEXT NOT NULL, " +
                        "`correct` INTEGER NOT NULL, `total` INTEGER NOT NULL, `durationSeconds` INTEGER NOT NULL, " +
                        "`takenAt` INTEGER NOT NULL, `epochDay` INTEGER NOT NULL)"
                )
            }
        }

        /**
         * v3 → v4 (Stage 6.2-D.3B) makes the two question-linked tables
         * revision-aware: `bookmark` and `wrong_answer` each gain a
         * `questionRevision` column recording the explicit content revision
         * of the question that was presented to the student.
         *
         * The migration is strictly additive and non-destructive:
         * `ALTER TABLE ... ADD COLUMN ... NOT NULL DEFAULT 1` preserves every
         * existing row, primary key, timestamp, selected index and counter,
         * and assigns revision 1 — the frozen D.3A content — to all legacy
         * records. No table is dropped or rebuilt, no uniqueness constraint
         * changes (the bookmark primary key stays `questionId`, since a
         * student bookmarks a question, not a revision of it), and no
         * destructive-migration fallback is registered anywhere.
         */
        internal val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "ALTER TABLE `bookmark` ADD COLUMN `questionRevision` INTEGER NOT NULL DEFAULT 1"
                )
                db.execSQL(
                    "ALTER TABLE `wrong_answer` ADD COLUMN `questionRevision` INTEGER NOT NULL DEFAULT 1"
                )
            }
        }

        fun build(context: Context): ChemAiDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                ChemAiDatabase::class.java,
                "chemai.db"
            )
                .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4)
                .build()
    }
}
