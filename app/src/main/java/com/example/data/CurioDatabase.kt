package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
  @PrimaryKey val lessonId: String,
  val currentStep: Int,
  val completed: Boolean,
  val completedAt: Long? = null,
)

@Entity(tableName = "flashcard_progress")
data class FlashcardProgressEntity(
  @PrimaryKey val cardId: String,
  val masteryLevel: Int,
  val lastReviewedAt: Long,
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val subjectId: String,
  val score: Int,
  val totalQuestions: Int,
  val xpEarned: Int,
  val completedAt: Long,
)

@Entity(tableName = "study_events")
data class StudyEventEntity(
  @PrimaryKey(autoGenerate = true) val id: Long = 0,
  val type: String,
  val xp: Int,
  val timestamp: Long,
)

@Dao
interface CurioDao {
  @Query("SELECT * FROM lesson_progress")
  fun observeLessonProgress(): Flow<List<LessonProgressEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertLessonProgress(progress: LessonProgressEntity)

  @Query("SELECT * FROM flashcard_progress")
  fun observeFlashcardProgress(): Flow<List<FlashcardProgressEntity>>

  @Insert(onConflict = OnConflictStrategy.REPLACE)
  suspend fun upsertFlashcardProgress(progress: FlashcardProgressEntity)

  @Query("DELETE FROM flashcard_progress WHERE cardId IN (:cardIds)")
  suspend fun resetFlashcards(cardIds: List<String>)

  @Query("SELECT * FROM quiz_attempts ORDER BY completedAt DESC")
  fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

  @Insert
  suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

  @Query("SELECT * FROM study_events ORDER BY timestamp DESC")
  fun observeStudyEvents(): Flow<List<StudyEventEntity>>

  @Insert
  suspend fun insertStudyEvent(event: StudyEventEntity)

  @Query("DELETE FROM lesson_progress")
  suspend fun clearLessons()

  @Query("DELETE FROM flashcard_progress")
  suspend fun clearFlashcards()

  @Query("DELETE FROM quiz_attempts")
  suspend fun clearQuizzes()

  @Query("DELETE FROM study_events")
  suspend fun clearEvents()
}

@Database(
  entities = [
    LessonProgressEntity::class,
    FlashcardProgressEntity::class,
    QuizAttemptEntity::class,
    StudyEventEntity::class,
  ],
  version = 1,
  exportSchema = false,
)
abstract class CurioDatabase : RoomDatabase() {
  abstract fun curioDao(): CurioDao

  companion object {
    @Volatile
    private var INSTANCE: CurioDatabase? = null

    fun getInstance(context: Context): CurioDatabase {
      return INSTANCE ?: synchronized(this) {
        INSTANCE ?: Room.databaseBuilder(
          context.applicationContext,
          CurioDatabase::class.java,
          "curio_academy.db",
        ).build().also { INSTANCE = it }
      }
    }
  }
}
