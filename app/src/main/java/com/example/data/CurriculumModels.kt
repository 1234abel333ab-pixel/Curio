package com.example.data

enum class SubjectId(
  val rawId: String,
  val label: String,
  val shortLabel: String,
  val tagline: String,
) {
  SCIENCE("science", "Science & Space", "Science", "Cosmos, biology & Earth systems"),
  HISTORY("history", "World History", "History", "Ideas, voyages & turning points"),
  LOGIC("logic", "Math & Logic", "Logic", "Patterns, paradoxes & clever proofs"),
  ARTS("arts", "Literature & Arts", "Arts", "Story craft, color & visual balance");

  companion object {
    fun fromId(id: String): SubjectId =
      entries.firstOrNull { it.rawId == id } ?: SCIENCE
  }
}

data class LessonStep(
  val title: String,
  val body: String,
  val keyIdea: String,
  val example: String? = null,
  val funFact: String? = null,
  val checkQuestion: String? = null,
  val checkOptions: List<String> = emptyList(),
  val checkCorrectIndex: Int = 0,
  val checkExplanation: String = "",
)

data class Lesson(
  val id: String,
  val subject: SubjectId,
  val title: String,
  val subtitle: String,
  val minutes: Int,
  val difficulty: String,
  val xpReward: Int,
  val steps: List<LessonStep>,
)

data class Flashcard(
  val id: String,
  val subject: SubjectId,
  val prompt: String,
  val answer: String,
  val memoryHook: String,
)

data class QuizQuestion(
  val id: String,
  val subject: SubjectId,
  val prompt: String,
  val options: List<String>,
  val correctIndex: Int,
  val explanation: String,
)

data class Achievement(
  val id: String,
  val title: String,
  val description: String,
  val unlocked: Boolean,
  val currentProgress: Int,
  val targetProgress: Int,
)

data class DayActivity(
  val dayLabel: String,
  val xp: Int,
  val isToday: Boolean,
)

data class SubjectSummary(
  val subject: SubjectId,
  val completedLessons: Int,
  val totalLessons: Int,
  val masteredCards: Int,
  val totalCards: Int,
  val bestQuizPercent: Int?,
)
