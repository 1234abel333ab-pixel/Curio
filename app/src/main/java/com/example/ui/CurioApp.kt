package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.data.CurriculumContent
import com.example.data.SubjectId
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.LessonReaderScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen

object CurioRoutes {
  const val LEARN = "learn"
  const val CARDS = "cards"
  const val QUIZ = "quiz"
  const val PROGRESS = "progress"
  const val LESSON = "lesson/{lessonId}"

  fun lessonRoute(lessonId: String): String = "lesson/$lessonId"
}

private enum class TopTab(
  val route: String,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
) {
  LEARN(CurioRoutes.LEARN, R.string.nav_learn, Icons.Rounded.MenuBook, Icons.Outlined.MenuBook, "nav_learn"),
  CARDS(CurioRoutes.CARDS, R.string.nav_cards, Icons.Rounded.Style, Icons.Outlined.Style, "nav_cards"),
  QUIZ(CurioRoutes.QUIZ, R.string.nav_quiz, Icons.Rounded.Quiz, Icons.Outlined.Quiz, "nav_quiz"),
  PROGRESS(CurioRoutes.PROGRESS, R.string.nav_progress, Icons.Rounded.BarChart, Icons.Outlined.BarChart, "nav_progress"),
}

@Composable
fun CurioApp(
  viewModel: CurioViewModel,
  isDarkMode: Boolean,
) {
  val navController = rememberNavController()
  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = backStackEntry?.destination?.route

  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val selectedHomeSubject by viewModel.selectedHomeSubject.collectAsStateWithLifecycle()
  val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
  val selectedCardSubject by viewModel.selectedCardSubject.collectAsStateWithLifecycle()
  val reviewOnly by viewModel.reviewOnly.collectAsStateWithLifecycle()

  var pendingQuizSubject by remember { mutableStateOf<SubjectId?>(null) }

  val showChrome = currentRoute in TopTab.entries.map { it.route }

  fun navigateTop(route: String) {
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) {
        saveState = true
      }
      launchSingleTop = true
      restoreState = true
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useRail = maxWidth >= 840.dp

    Scaffold(
      contentWindowInsets = WindowInsets.safeDrawing,
      containerColor = MaterialTheme.colorScheme.background,
      bottomBar = {
        if (showChrome && !useRail) {
          NavigationBar(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            tonalElevation = 2.dp,
          ) {
            TopTab.entries.forEach { tab ->
              val selected = currentRoute == tab.route
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTop(tab.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                    contentDescription = stringResource(tab.labelRes),
                  )
                },
                label = { Text(stringResource(tab.labelRes)) },
                colors = NavigationBarItemDefaults.colors(
                  selectedIconColor = MaterialTheme.colorScheme.primary,
                  selectedTextColor = MaterialTheme.colorScheme.primary,
                  indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                  unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                  unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
                modifier = Modifier.testTag(tab.testTag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(
        modifier = Modifier
          .fillMaxSize()
          .padding(innerPadding),
      ) {
        if (showChrome && useRail) {
          NavigationRail(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            modifier = Modifier.fillMaxHeight(),
          ) {
            TopTab.entries.forEach { tab ->
              val selected = currentRoute == tab.route
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTop(tab.route) },
                icon = {
                  Icon(
                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                    contentDescription = stringResource(tab.labelRes),
                  )
                },
                label = { Text(stringResource(tab.labelRes)) },
                colors = NavigationRailItemDefaults.colors(
                  selectedIconColor = MaterialTheme.colorScheme.primary,
                  selectedTextColor = MaterialTheme.colorScheme.primary,
                  indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                  unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                  unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
                modifier = Modifier.testTag(tab.testTag),
              )
            }
          }
        }

        NavHost(
          navController = navController,
          startDestination = CurioRoutes.LEARN,
          modifier = Modifier.weight(1f),
        ) {
          composable(CurioRoutes.LEARN) {
            LearnScreen(
              uiState = uiState,
              selectedSubject = selectedHomeSubject,
              searchQuery = searchQuery,
              onSelectSubject = viewModel::selectHomeSubject,
              onSearchQueryChange = viewModel::updateSearchQuery,
              onOpenLesson = { lessonId ->
                navController.navigate(CurioRoutes.lessonRoute(lessonId))
              },
            )
          }

          composable(CurioRoutes.CARDS) {
            FlashcardsScreen(
              uiState = uiState,
              selectedSubject = selectedCardSubject,
              reviewOnly = reviewOnly,
              onSelectSubject = viewModel::selectCardSubject,
              onToggleReviewOnly = viewModel::toggleReviewOnly,
              onRateCard = viewModel::rateFlashcard,
              onResetDeck = viewModel::resetDeck,
            )
          }

          composable(CurioRoutes.QUIZ) {
            QuizScreen(
              uiState = uiState,
              initialSubjectRequest = pendingQuizSubject,
              onConsumeInitialSubject = { pendingQuizSubject = null },
              onRecordAttempt = viewModel::recordQuizAttempt,
            )
          }

          composable(CurioRoutes.PROGRESS) {
            ProgressScreen(
              uiState = uiState,
              isDarkMode = isDarkMode,
              onToggleDarkMode = viewModel::setDarkTheme,
              onResetAllProgress = viewModel::resetAllProgress,
            )
          }

          composable(
            route = CurioRoutes.LESSON,
            arguments = listOf(navArgument("lessonId") { type = NavType.StringType }),
          ) { entry ->
            val lessonId = entry.arguments?.getString("lessonId").orEmpty()
            val lesson = CurriculumContent.lessonById(lessonId) ?: CurriculumContent.lessons.first()
            val savedProgress = uiState.lessonProgressMap[lesson.id]

            LessonReaderScreen(
              lesson = lesson,
              initialStep = if (savedProgress?.completed == true) 0 else (savedProgress?.currentStep ?: 0),
              wasAlreadyCompleted = savedProgress?.completed == true,
              onStepChanged = { step -> viewModel.saveLessonStep(lesson.id, step) },
              onCompleteLesson = { viewModel.completeLesson(lesson) },
              onBack = { navController.popBackStack() },
              onPracticeCards = { subject ->
                viewModel.selectCardSubject(subject)
                navController.popBackStack()
                navigateTop(CurioRoutes.CARDS)
              },
              onTakeQuiz = { subject ->
                pendingQuizSubject = subject
                navController.popBackStack()
                navigateTop(CurioRoutes.QUIZ)
              },
            )
          }
        }
      }
    }
  }
}
