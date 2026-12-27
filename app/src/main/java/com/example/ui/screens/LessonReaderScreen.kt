package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.TipsAndUpdates
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.Lesson
import com.example.data.LessonStep
import com.example.data.SubjectId
import com.example.ui.components.SubjectArtwork
import com.example.ui.components.colors
import com.example.ui.theme.CurioThemeExtras

@Composable
fun LessonReaderScreen(
  lesson: Lesson,
  initialStep: Int,
  wasAlreadyCompleted: Boolean,
  onStepChanged: (Int) -> Unit,
  onCompleteLesson: () -> Unit,
  onBack: () -> Unit,
  onPracticeCards: (SubjectId) -> Unit,
  onTakeQuiz: (SubjectId) -> Unit,
) {
  BackHandler(onBack = onBack)

  val safeInitial = initialStep.coerceIn(0, (lesson.steps.size - 1).coerceAtLeast(0))
  var currentStepIndex by remember(lesson.id) { mutableIntStateOf(safeInitial) }
  var showCompletion by remember(lesson.id) { mutableStateOf(false) }
  val selectedAnswers = remember(lesson.id) { mutableStateMapOf<Int, Int>() }
  val sColors = lesson.subject.colors()

  val progressTarget = if (showCompletion) 1f else {
    ((currentStepIndex + 1).toFloat() / lesson.steps.size.coerceAtLeast(1).toFloat())
  }
  val animatedProgress by animateFloatAsState(
    targetValue = progressTarget,
    animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
    label = "lesson_progress",
  )

  LaunchedEffect(currentStepIndex) {
    if (!showCompletion) {
      onStepChanged(currentStepIndex)
    }
  }

  Scaffold(
    contentWindowInsets = WindowInsets(0, 0, 0, 0),
    containerColor = MaterialTheme.colorScheme.background,
    topBar = {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 12.dp, vertical = 8.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          IconButton(
            onClick = onBack,
            modifier = Modifier.testTag("lesson_back_button"),
          ) {
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
              contentDescription = stringResource(R.string.cd_back),
            )
          }
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = lesson.subject.shortLabel.uppercase(),
              style = MaterialTheme.typography.labelSmall,
              color = sColors.accent,
            )
            Text(
              text = if (showCompletion) {
                stringResource(R.string.lesson_complete_title)
              } else {
                stringResource(R.string.lesson_step_format, currentStepIndex + 1, lesson.steps.size)
              },
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
          Surface(
            shape = RoundedCornerShape(10.dp),
            color = sColors.tint,
          ) {
            Text(
              text = "+${lesson.xpReward} XP",
              style = MaterialTheme.typography.labelSmall,
              color = sColors.accent,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            )
          }
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
          progress = { animatedProgress },
          color = if (showCompletion) CurioThemeExtras.colors.success else sColors.accent,
          trackColor = MaterialTheme.colorScheme.surfaceContainer,
          modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            .height(6.dp)
            .clip(CircleShape),
        )
      }
    },
    bottomBar = {
      if (!showCompletion) {
        Surface(
          color = MaterialTheme.colorScheme.background,
          tonalElevation = 2.dp,
          modifier = Modifier.fillMaxWidth(),
        ) {
          Row(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            if (currentStepIndex > 0) {
              OutlinedButton(
                onClick = { currentStepIndex-- },
                shape = RoundedCornerShape(16.dp),
                contentPadding = PaddingValues(horizontal = 18.dp, vertical = 14.dp),
                modifier = Modifier.testTag("lesson_prev_button"),
              ) {
                Text(stringResource(R.string.lesson_previous))
              }
            }
            val isLastStep = currentStepIndex == lesson.steps.lastIndex
            Button(
              onClick = {
                if (isLastStep) {
                  onCompleteLesson()
                  showCompletion = true
                } else {
                  currentStepIndex++
                }
              },
              shape = RoundedCornerShape(16.dp),
              colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
              contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
              modifier = Modifier
                .weight(1f)
                .testTag(if (isLastStep) "lesson_finish_button" else "lesson_next_button"),
            ) {
              Text(
                text = stringResource(if (isLastStep) R.string.lesson_finish else R.string.lesson_next),
                style = MaterialTheme.typography.labelLarge,
              )
              Spacer(modifier = Modifier.width(6.dp))
              Icon(
                imageVector = if (isLastStep) Icons.Rounded.CheckCircle else Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
              )
            }
          }
        }
      }
    },
  ) { innerPadding ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      if (showCompletion) {
        LessonCompletedView(
          lesson = lesson,
          earnedXp = if (wasAlreadyCompleted) 0 else lesson.xpReward,
          onPracticeCards = { onPracticeCards(lesson.subject) },
          onTakeQuiz = { onTakeQuiz(lesson.subject) },
          onBackHome = onBack,
          modifier = Modifier
            .widthIn(max = 600.dp)
            .fillMaxSize(),
        )
      } else {
        AnimatedContent(
          targetState = currentStepIndex,
          transitionSpec = {
            if (targetState > initialState) {
              (slideInHorizontally { it / 5 } + fadeIn()) togetherWith
                (slideOutHorizontally { -it / 5 } + fadeOut())
            } else {
              (slideInHorizontally { -it / 5 } + fadeIn()) togetherWith
                (slideOutHorizontally { it / 5 } + fadeOut())
            }
          },
          label = "lesson_step_content",
        ) { stepIndex ->
          val step = lesson.steps[stepIndex]
          LessonStepBody(
            lesson = lesson,
            step = step,
            showArtwork = stepIndex == 0,
            selectedAnswer = selectedAnswers[stepIndex],
            onSelectAnswer = { optionIndex -> selectedAnswers[stepIndex] = optionIndex },
            modifier = Modifier
              .widthIn(max = 640.dp)
              .fillMaxSize(),
          )
        }
      }
    }
  }
}

@Composable
private fun LessonStepBody(
  lesson: Lesson,
  step: LessonStep,
  showArtwork: Boolean,
  selectedAnswer: Int?,
  onSelectAnswer: (Int) -> Unit,
  modifier: Modifier = Modifier,
) {
  val sColors = lesson.subject.colors()
  val extras = CurioThemeExtras.colors

  Column(
    modifier = modifier
      .verticalScroll(rememberScrollState())
      .padding(horizontal = 20.dp, vertical = 12.dp),
    verticalArrangement = Arrangement.spacedBy(18.dp),
  ) {
    if (showArtwork) {
      Surface(
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier
          .fillMaxWidth()
          .height(176.dp),
      ) {
        SubjectArtwork(subject = lesson.subject, modifier = Modifier.fillMaxSize())
      }
      Text(
        text = lesson.title,
        style = MaterialTheme.typography.displaySmall,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }

    Text(
      text = step.title,
      style = MaterialTheme.typography.headlineLarge,
      color = if (showArtwork) sColors.accent else MaterialTheme.colorScheme.onBackground,
    )

    Text(
      text = step.body,
      style = MaterialTheme.typography.bodyLarge,
      color = MaterialTheme.colorScheme.onSurface,
    )

    // Key Idea Callout
    Surface(
      shape = RoundedCornerShape(18.dp),
      color = sColors.tint,
      border = BorderStroke(1.dp, sColors.accent.copy(alpha = 0.25f)),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Row(
        modifier = Modifier.padding(18.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Icon(
          imageVector = Icons.Rounded.Lightbulb,
          contentDescription = null,
          tint = sColors.accent,
          modifier = Modifier.size(22.dp),
        )
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = stringResource(R.string.lesson_key_idea),
            style = MaterialTheme.typography.labelSmall,
            color = sColors.accent,
          )
          Text(
            text = step.keyIdea,
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
      }
    }

    // Optional Real-World Example
    step.example?.let { exampleText ->
      Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.padding(18.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Icon(
            imageVector = Icons.Rounded.AutoAwesome,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.tertiary,
            modifier = Modifier.size(20.dp),
          )
          Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
              text = stringResource(R.string.lesson_example_label),
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.tertiary,
            )
            Text(
              text = exampleText,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }
      }
    }

    // Optional Fun Fact
    step.funFact?.let { factText ->
      Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Row(
          modifier = Modifier.padding(18.dp),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Icon(
            imageVector = Icons.Rounded.TipsAndUpdates,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.size(20.dp),
          )
          Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
              text = stringResource(R.string.lesson_did_you_know),
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.secondary,
            )
            Text(
              text = factText,
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSecondaryContainer,
            )
          }
        }
      }
    }

    // Optional Inline Quick Check
    if (step.checkQuestion != null && step.checkOptions.isNotEmpty()) {
      Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(18.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Text(
            text = stringResource(R.string.lesson_quick_check),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = step.checkQuestion,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
          step.checkOptions.forEachIndexed { index, option ->
            val answered = selectedAnswer != null
            val isChosen = selectedAnswer == index
            val isCorrectOption = index == step.checkCorrectIndex
            val bgColor = when {
              !answered -> MaterialTheme.colorScheme.surfaceContainerLow
              isCorrectOption -> extras.successContainer
              isChosen -> MaterialTheme.colorScheme.errorContainer
              else -> MaterialTheme.colorScheme.surfaceContainerLow
            }
            val borderColor = when {
              !answered -> MaterialTheme.colorScheme.outlineVariant
              isCorrectOption -> extras.success
              isChosen -> MaterialTheme.colorScheme.error
              else -> MaterialTheme.colorScheme.outlineVariant
            }

            Surface(
              shape = RoundedCornerShape(14.dp),
              color = bgColor,
              border = BorderStroke(if (isChosen || (answered && isCorrectOption)) 1.5.dp else 1.dp, borderColor),
              modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .clickable(enabled = !answered) { onSelectAnswer(index) }
                .testTag("quick_check_option_$index"),
            ) {
              Text(
                text = option,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
              )
            }
          }

          AnimatedVisibility(visible = selectedAnswer != null) {
            val isRight = selectedAnswer == step.checkCorrectIndex
            Text(
              text = (if (isRight) "✓ " else "Note: ") + step.checkExplanation,
              style = MaterialTheme.typography.bodySmall,
              color = if (isRight) extras.success else MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.padding(top = 4.dp),
            )
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(16.dp))
  }
}

@Composable
private fun LessonCompletedView(
  lesson: Lesson,
  earnedXp: Int,
  onPracticeCards: () -> Unit,
  onTakeQuiz: () -> Unit,
  onBackHome: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier
      .verticalScroll(rememberScrollState())
      .padding(horizontal = 24.dp, vertical = 32.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center,
  ) {
    Box(
      modifier = Modifier
        .size(92.dp)
        .clip(CircleShape)
        .background(CurioThemeExtras.colors.successContainer),
      contentAlignment = Alignment.Center,
    ) {
      Icon(
        imageVector = Icons.Rounded.Verified,
        contentDescription = null,
        tint = CurioThemeExtras.colors.success,
        modifier = Modifier.size(48.dp),
      )
    }

    Spacer(modifier = Modifier.height(20.dp))

    Text(
      text = stringResource(R.string.lesson_complete_title),
      style = MaterialTheme.typography.displaySmall,
      color = MaterialTheme.colorScheme.onBackground,
      textAlign = TextAlign.Center,
    )

    Spacer(modifier = Modifier.height(10.dp))

    Text(
      text = if (earnedXp > 0) {
        stringResource(R.string.lesson_complete_subtitle, earnedXp, lesson.subject.label)
      } else {
        "Great review of ${lesson.title}. Keep exploring or test yourself with flashcards and quizzes."
      },
      style = MaterialTheme.typography.bodyLarge,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      textAlign = TextAlign.Center,
    )

    Spacer(modifier = Modifier.height(32.dp))

    Button(
      onClick = onTakeQuiz,
      shape = RoundedCornerShape(16.dp),
      colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
      contentPadding = PaddingValues(vertical = 15.dp),
      modifier = Modifier
        .fillMaxWidth()
        .testTag("lesson_complete_quiz_button"),
    ) {
      Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
      Spacer(modifier = Modifier.width(8.dp))
      Text(stringResource(R.string.lesson_take_quiz), style = MaterialTheme.typography.labelLarge)
    }

    Spacer(modifier = Modifier.height(12.dp))

    OutlinedButton(
      onClick = onPracticeCards,
      shape = RoundedCornerShape(16.dp),
      contentPadding = PaddingValues(vertical = 15.dp),
      modifier = Modifier
        .fillMaxWidth()
        .testTag("lesson_complete_cards_button"),
    ) {
      Icon(Icons.Rounded.Style, contentDescription = null, modifier = Modifier.size(18.dp))
      Spacer(modifier = Modifier.width(8.dp))
      Text(stringResource(R.string.lesson_practice_cards), style = MaterialTheme.typography.labelLarge)
    }

    Spacer(modifier = Modifier.height(12.dp))

    Button(
      onClick = onBackHome,
      shape = RoundedCornerShape(16.dp),
      colors = ButtonDefaults.buttonColors(
        containerColor = MaterialTheme.colorScheme.surfaceContainer,
        contentColor = MaterialTheme.colorScheme.onSurface,
      ),
      contentPadding = PaddingValues(vertical = 15.dp),
      modifier = Modifier
        .fillMaxWidth()
        .testTag("lesson_complete_home_button"),
    ) {
      Text(stringResource(R.string.lesson_back_home), style = MaterialTheme.typography.labelLarge)
    }
  }
}
