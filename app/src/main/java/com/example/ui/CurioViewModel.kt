package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.Achievement
import com.example.data.CurioRepository
import com.example.data.CurriculumContent
import com.example.data.DayActivity
import com.example.data.FlashcardProgressEntity
import com.example.data.Lesson
import com.example.data.LessonProgressEntity
import com.example.data.QuizAttemptEntity
import com.example.data.StudyEventEntity
import com.example.data.SubjectId
import com.example.data.SubjectSummary
import com.example.data.UserPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

data class CurioUiState(
  val lessonProgressMap: Map<String, LessonProgressEntity> = emptyMap(),
  val flashcardProgressMap: Map<String, FlashcardProgressEntity> = emptyMap(),
  val quizAttempts: List<QuizAttemptEntity> = emptyList(),
  val totalXp: Int = 0,
  val streakDays: Int = 0,
  val completedLessonsCount: Int = 0,
  val totalLessonsCount: Int = CurriculumContent.lessons.size,
  val masteredCardsCount: Int = 0,
  val totalCardsCount: Int = CurriculumContent.flashcards.size,
  val overallMasteryPercent: Int = 0,
  val subjectSummaries: List<SubjectSummary> = emptyList(),
  val weeklyActivity: List<DayActivity> = emptyList(),
  val achievements: List<Achievement> = emptyList(),
  val featuredLesson: Lesson = CurriculumContent.lessons.first(),
  val featuredIsResume: Boolean = false,
  val darkThemeOverride: Boolean? = null,
)

class CurioViewModel(
  private val repository: CurioRepository,
  private val preferences: UserPreferences,
) : ViewModel() {

  private val _selectedHomeSubject = MutableStateFlow<SubjectId?>(null)
  val selectedHomeSubject: StateFlow<SubjectId?> = _selectedHomeSubject

  private val _searchQuery = MutableStateFlow("")
  val searchQuery: StateFlow<String> = _searchQuery

  private val _selectedCardSubject = MutableStateFlow<SubjectId?>(null)
  val selectedCardSubject: StateFlow<SubjectId?> = _selectedCardSubject

  private val _reviewOnly = MutableStateFlow(false)
  val reviewOnly: StateFlow<Boolean> = _reviewOnly

  val uiState: StateFlow<CurioUiState> = combine(
    repository.lessonProgress,
    repository.flashcardProgress,
    repository.quizAttempts,
    repository.studyEvents,
    preferences.darkThemeFlow,
  ) { lessons, cards, quizzes, events, darkOverride ->
    buildUiState(lessons, cards, quizzes, events, darkOverride)
  }.stateIn(
    scope = viewModelScope,
    started = SharingStarted.WhileSubscribed(5_000),
    initialValue = buildUiState(emptyList(), emptyList(), emptyList(), emptyList(), null),
  )

  fun selectHomeSubject(subject: SubjectId?) {
    _selectedHomeSubject.value = subject
  }

  fun updateSearchQuery(query: String) {
    _searchQuery.value = query
  }

  fun selectCardSubject(subject: SubjectId?) {
    _selectedCardSubject.value = subject
  }

  fun toggleReviewOnly() {
    _reviewOnly.value = !_reviewOnly.value
  }

  fun saveLessonStep(lessonId: String, step: Int) {
    val alreadyCompleted = uiState.value.lessonProgressMap[lessonId]?.completed == true
    viewModelScope.launch {
      repository.saveLessonStep(lessonId, step, alreadyCompleted)
    }
  }

  fun completeLesson(lesson: Lesson) {
    val alreadyCompleted = uiState.value.lessonProgressMap[lesson.id]?.completed == true
    viewModelScope.launch {
      repository.markLessonComplete(lesson, firstTime = !alreadyCompleted)
    }
  }

  fun rateFlashcard(cardId: String, mastered: Boolean) {
    val previouslyMastered = (uiState.value.flashcardProgressMap[cardId]?.masteryLevel ?: 0) >= 1
    viewModelScope.launch {
      repository.rateFlashcard(cardId, mastered, previouslyMastered)
    }
  }

  fun resetDeck(subject: SubjectId?) {
    val ids = CurriculumContent.flashcardsFor(subject).map { it.id }
    viewModelScope.launch {
      repository.resetDeck(ids)
    }
  }

  fun recordQuizAttempt(subjectKey: String, score: Int, total: Int, onRecorded: (Int) -> Unit) {
    viewModelScope.launch {
      val xp = repository.recordQuizAttempt(subjectKey, score, total)
      onRecorded(xp)
    }
  }

  fun setDarkTheme(enabled: Boolean) {
    viewModelScope.launch {
      preferences.setDarkTheme(enabled)
    }
  }

  fun resetAllProgress() {
    viewModelScope.launch {
      repository.resetAllProgress()
    }
  }

  private fun buildUiState(
    lessonRows: List<LessonProgressEntity>,
    cardRows: List<FlashcardProgressEntity>,
    quizzes: List<QuizAttemptEntity>,
    events: List<StudyEventEntity>,
    darkOverride: Boolean?,
  ): CurioUiState {
    val lessonMap = lessonRows.associateBy { it.lessonId }
    val cardMap = cardRows.associateBy { it.cardId }

    val completedLessons = CurriculumContent.lessons.count { lessonMap[it.id]?.completed == true }
    val masteredCards = CurriculumContent.flashcards.count { (cardMap[it.id]?.masteryLevel ?: 0) >= 1 }
    val totalXp = events.sumOf { it.xp }
    val streak = calculateStreak(events)

    val totalUnits = CurriculumContent.lessons.size + CurriculumContent.flashcards.size + SubjectId.entries.size
    val passedSubjects = SubjectId.entries.count { subject ->
      quizzes.any { it.subjectId == subject.rawId && it.totalQuestions > 0 && (it.score * 100 / it.totalQuestions) >= 60 }
    }
    val masteryPct = if (totalUnits == 0) 0 else {
      ((completedLessons + masteredCards + passedSubjects) * 100 / totalUnits).coerceIn(0, 100)
    }

    val summaries = SubjectId.entries.map { subject ->
      val subjectLessons = CurriculumContent.lessonsFor(subject)
      val subjectCards = CurriculumContent.flashcardsFor(subject)
      val bestQuiz = quizzes
        .filter { it.subjectId == subject.rawId && it.totalQuestions > 0 }
        .maxOfOrNull { (it.score * 100) / it.totalQuestions }
      SubjectSummary(
        subject = subject,
        completedLessons = subjectLessons.count { lessonMap[it.id]?.completed == true },
        totalLessons = subjectLessons.size,
        masteredCards = subjectCards.count { (cardMap[it.id]?.masteryLevel ?: 0) >= 1 },
        totalCards = subjectCards.size,
        bestQuizPercent = bestQuiz,
      )
    }

    // Pick in-progress lesson first, then first incomplete lesson, then first lesson
    val inProgress = CurriculumContent.lessons.firstOrNull { lesson ->
      val p = lessonMap[lesson.id]
      p != null && !p.completed && p.currentStep > 0
    }
    val nextIncomplete = CurriculumContent.lessons.firstOrNull { lessonMap[it.id]?.completed != true }
    val featured = inProgress ?: nextIncomplete ?: CurriculumContent.lessons.first()

    val hasPerfectQuiz = quizzes.any { it.totalQuestions > 0 && it.score == it.totalQuestions }
    val subjectsWithCompletedLesson = SubjectId.entries.count { subj ->
      CurriculumContent.lessonsFor(subj).any { lessonMap[it.id]?.completed == true }
    }

    val achievements = listOf(
      Achievement(
        id = "first_lesson",
        title = "First Spark",
        description = "Finish your first lesson",
        unlocked = completedLessons >= 1,
        currentProgress = completedLessons.coerceAtMost(1),
        targetProgress = 1,
      ),
      Achievement(
        id = "curious_scholar",
        title = "Curious Mind",
        description = "Complete 4 lessons",
        unlocked = completedLessons >= 4,
        currentProgress = completedLessons.coerceAtMost(4),
        targetProgress = 4,
      ),
      Achievement(
        id = "card_keeper",
        title = "Recall Builder",
        description = "Master 5 flashcards",
        unlocked = masteredCards >= 5,
        currentProgress = masteredCards.coerceAtMost(5),
        targetProgress = 5,
      ),
      Achievement(
        id = "perfect_quiz",
        title = "Sharp Eye",
        description = "Score 100% on any quiz",
        unlocked = hasPerfectQuiz,
        currentProgress = if (hasPerfectQuiz) 1 else 0,
        targetProgress = 1,
      ),
      Achievement(
        id = "polymath",
        title = "Polymath",
        description = "Finish a lesson in all 4 subjects",
        unlocked = subjectsWithCompletedLesson >= 4,
        currentProgress = subjectsWithCompletedLesson.coerceAtMost(4),
        targetProgress = 4,
      ),
      Achievement(
        id = "streak_three",
        title = "Steady Rhythm",
        description = "Reach a 3-day study streak",
        unlocked = streak >= 3,
        currentProgress = streak.coerceAtMost(3),
        targetProgress = 3,
      ),
    )

    return CurioUiState(
      lessonProgressMap = lessonMap,
      flashcardProgressMap = cardMap,
      quizAttempts = quizzes,
      totalXp = totalXp,
      streakDays = streak,
      completedLessonsCount = completedLessons,
      totalLessonsCount = CurriculumContent.lessons.size,
      masteredCardsCount = masteredCards,
      totalCardsCount = CurriculumContent.flashcards.size,
      overallMasteryPercent = masteryPct,
      subjectSummaries = summaries,
      weeklyActivity = buildWeeklyActivity(events),
      achievements = achievements,
      featuredLesson = featured,
      featuredIsResume = inProgress != null,
      darkThemeOverride = darkOverride,
    )
  }

  private fun calculateStreak(events: List<StudyEventEntity>): Int {
    if (events.isEmpty()) return 0
    val dayFmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    val activeDays = events.map { dayFmt.format(it.timestamp) }.toSet()

    val cal = Calendar.getInstance()
    val todayKey = dayFmt.format(cal.time)
    if (!activeDays.contains(todayKey)) {
      cal.add(Calendar.DAY_OF_YEAR, -1)
      if (!activeDays.contains(dayFmt.format(cal.time))) return 0
    }

    var streak = 0
    while (activeDays.contains(dayFmt.format(cal.time))) {
      streak++
      cal.add(Calendar.DAY_OF_YEAR, -1)
    }
    return streak
  }

  private fun buildWeeklyActivity(events: List<StudyEventEntity>): List<DayActivity> {
    val dayKeyFmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    val labelFmt = SimpleDateFormat("EEE", Locale.US)
    val xpByDay = events.groupBy { dayKeyFmt.format(it.timestamp) }
      .mapValues { entry -> entry.value.sumOf { it.xp } }

    val result = mutableListOf<DayActivity>()
    for (daysAgo in 6 downTo 0) {
      val cal = Calendar.getInstance()
      cal.add(Calendar.DAY_OF_YEAR, -daysAgo)
      val key = dayKeyFmt.format(cal.time)
      val label = labelFmt.format(cal.time).take(1)
      result.add(
        DayActivity(
          dayLabel = label,
          xp = xpByDay[key] ?: 0,
          isToday = daysAgo == 0,
        )
      )
    }
    return result
  }

  companion object {
    fun factory(repository: CurioRepository, preferences: UserPreferences): ViewModelProvider.Factory =
      object : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
          return CurioViewModel(repository, preferences) as T
        }
      }
  }
}
