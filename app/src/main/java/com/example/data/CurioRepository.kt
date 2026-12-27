package com.example.data

import kotlinx.coroutines.flow.Flow

class CurioRepository(private val dao: CurioDao) {
  val lessonProgress: Flow<List<LessonProgressEntity>> = dao.observeLessonProgress()
  val flashcardProgress: Flow<List<FlashcardProgressEntity>> = dao.observeFlashcardProgress()
  val quizAttempts: Flow<List<QuizAttemptEntity>> = dao.observeQuizAttempts()
  val studyEvents: Flow<List<StudyEventEntity>> = dao.observeStudyEvents()

  suspend fun saveLessonStep(lessonId: String, step: Int, alreadyCompleted: Boolean) {
    dao.upsertLessonProgress(
      LessonProgressEntity(
        lessonId = lessonId,
        currentStep = step,
        completed = alreadyCompleted,
        completedAt = if (alreadyCompleted) System.currentTimeMillis() else null,
      )
    )
  }

  suspend fun markLessonComplete(lesson: Lesson, firstTime: Boolean) {
    val now = System.currentTimeMillis()
    dao.upsertLessonProgress(
      LessonProgressEntity(
        lessonId = lesson.id,
        currentStep = (lesson.steps.size - 1).coerceAtLeast(0),
        completed = true,
        completedAt = now,
      )
    )
    if (firstTime) {
      dao.insertStudyEvent(StudyEventEntity(type = "lesson", xp = lesson.xpReward, timestamp = now))
    }
  }

  suspend fun rateFlashcard(cardId: String, mastered: Boolean, previouslyMastered: Boolean) {
    val now = System.currentTimeMillis()
    dao.upsertFlashcardProgress(
      FlashcardProgressEntity(
        cardId = cardId,
        masteryLevel = if (mastered) 1 else 0,
        lastReviewedAt = now,
      )
    )
    if (mastered && !previouslyMastered) {
      dao.insertStudyEvent(StudyEventEntity(type = "card", xp = 10, timestamp = now))
    }
  }

  suspend fun resetDeck(cardIds: List<String>) {
    if (cardIds.isNotEmpty()) {
      dao.resetFlashcards(cardIds)
    }
  }

  suspend fun recordQuizAttempt(subjectId: String, score: Int, total: Int): Int {
    val xp = score * 15 + if (score == total && total > 0) 25 else 0
    val now = System.currentTimeMillis()
    dao.insertQuizAttempt(
      QuizAttemptEntity(
        subjectId = subjectId,
        score = score,
        totalQuestions = total,
        xpEarned = xp,
        completedAt = now,
      )
    )
    if (xp > 0) {
      dao.insertStudyEvent(StudyEventEntity(type = "quiz", xp = xp, timestamp = now))
    }
    return xp
  }

  suspend fun resetAllProgress() {
    dao.clearLessons()
    dao.clearFlashcards()
    dao.clearQuizzes()
    dao.clearEvents()
  }
}
