package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumContent
import com.example.data.QuizQuestion
import com.example.data.SubjectId
import com.example.ui.CurioUiState
import com.example.ui.components.colors
import com.example.ui.components.subjectIconForMixed
import com.example.ui.theme.CurioThemeExtras

private data class ActiveQuizSession(
  val key: String,
  val title: String,
  val subject: SubjectId?,
  val questions: List<QuizQuestion>,
)

@Composable
fun QuizScreen(
  uiState: CurioUiState,
  initialSubjectRequest: SubjectId?,
  onConsumeInitialSubject: () -> Unit,
  onRecordAttempt: (subjectKey: String, score: Int, total: Int, onXp: (Int) -> Unit) -> Unit,
  modifier: Modifier = Modifier,
) {
  var activeSession by remember {
    val start = initialSubjectRequest?.let { subj ->
      ActiveQuizSession(
        key = subj.rawId,
        title = subj.label,
        subject = subj,
        questions = CurriculumContent.quizFor(subj),
      )
    }
    mutableStateOf(start)
  }

  // Consume one-shot launch trigger safely outside composition
  LaunchedEffect(initialSubjectRequest) {
    if (initialSubjectRequest != null) {
      onConsumeInitialSubject()
    }
  }

  val session = activeSession
  if (session == null) {
    QuizStudioHub(
      uiState = uiState,
      onStartMixed = {
        activeSession = ActiveQuizSession(
          key = "mixed",
          title = "Mixed Challenge",
          subject = null,
          questions = CurriculumContent.quizFor(null),
        )
      },
      onStartSubject = { subject ->
        activeSession = ActiveQuizSession(
          key = subject.rawId,
          title = subject.label,
          subject = subject,
          questions = CurriculumContent.quizFor(subject),
        )
      },
      modifier = modifier,
    )
  } else {
    ActiveQuizRunner(
      session = session,
      onExit = { activeSession = null },
      onRestart = {
        activeSession = ActiveQuizSession(
          key = session.key,
          title = session.title,
          subject = session.subject,
          questions = CurriculumContent.quizFor(session.subject),
        )
      },
      onRecordAttempt = onRecordAttempt,
      modifier = modifier,
    )
  }
}

@Composable
private fun QuizStudioHub(
  uiState: CurioUiState,
  onStartMixed: () -> Unit,
  onStartSubject: (SubjectId) -> Unit,
  modifier: Modifier = Modifier,
) {
  val mixedBest = remember(uiState.quizAttempts) {
    uiState.quizAttempts
      .filter { it.subjectId == "mixed" && it.totalQuestions > 0 }
      .maxOfOrNull { (it.score * 100) / it.totalQuestions }
  }

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background),
    contentAlignment = Alignment.TopCenter,
  ) {
    LazyColumn(
      modifier = Modifier
        .widthIn(max = 640.dp)
        .fillMaxSize()
        .testTag("quiz_studio_list"),
      contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      item {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          Text(
            text = stringResource(R.string.quiz_title),
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = stringResource(R.string.quiz_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      // Mixed Challenge Hero Card
      item {
        Surface(
          shape = RoundedCornerShape(24.dp),
          shadowElevation = 3.dp,
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .clickable(onClick = onStartMixed)
            .testTag("quiz_mixed_card"),
        ) {
          Box(
            modifier = Modifier
              .fillMaxWidth()
              .background(
                Brush.linearGradient(
                  listOf(Color(0xFFC85432), Color(0xFF9F3E21))
                )
              )
              .padding(22.dp),
          ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
              Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
              ) {
                Surface(
                  shape = RoundedCornerShape(10.dp),
                  color = Color.White.copy(alpha = 0.2f),
                ) {
                  Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                  ) {
                    Icon(
                      imageVector = subjectIconForMixed(),
                      contentDescription = null,
                      tint = Color.White,
                      modifier = Modifier.size(15.dp),
                    )
                    Text(
                      text = "8 QUESTIONS",
                      style = MaterialTheme.typography.labelSmall,
                      color = Color.White,
                    )
                  }
                }
                Text(
                  text = mixedBest?.let { stringResource(R.string.quiz_best_score, it) } ?: "NEW",
                  style = MaterialTheme.typography.labelMedium,
                  color = Color(0xFFFFE5D0),
                )
              }

              Text(
                text = stringResource(R.string.quiz_mixed_title),
                style = MaterialTheme.typography.headlineLarge,
                color = Color.White,
              )
              Text(
                text = stringResource(R.string.quiz_mixed_desc),
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f),
              )

              Button(
                onClick = onStartMixed,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                  containerColor = Color(0xFFFAF8F3),
                  contentColor = Color(0xFF7D2E16),
                ),
                modifier = Modifier.testTag("quiz_mixed_start_button"),
              ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(stringResource(R.string.quiz_start), style = MaterialTheme.typography.labelLarge)
              }
            }
          }
        }
      }

      // Subject quiz cards
      items(SubjectId.entries, key = { it.rawId }) { subject ->
        val summary = uiState.subjectSummaries.firstOrNull { it.subject == subject }
        val sColors = subject.colors()
        val count = CurriculumContent.quizFor(subject).size

        Surface(
          shape = RoundedCornerShape(20.dp),
          color = MaterialTheme.colorScheme.surfaceContainerLowest,
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
          modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable { onStartSubject(subject) }
            .testTag("quiz_card_${subject.rawId}"),
        ) {
          Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            Box(
              modifier = Modifier
                .size(54.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(sColors.tint),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = sColors.icon,
                contentDescription = null,
                tint = sColors.accent,
                modifier = Modifier.size(26.dp),
              )
            }
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
              Text(
                text = subject.label,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
              Text(
                text = "$count questions · " + (
                  summary?.bestQuizPercent?.let { stringResource(R.string.quiz_best_score, it) }
                    ?: stringResource(R.string.quiz_not_taken)
                  ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Icon(
              imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
              contentDescription = null,
              tint = sColors.accent,
            )
          }
        }
      }

      item { Spacer(modifier = Modifier.height(16.dp)) }
    }
  }
}

@Composable
private fun ActiveQuizRunner(
  session: ActiveQuizSession,
  onExit: () -> Unit,
  onRestart: () -> Unit,
  onRecordAttempt: (subjectKey: String, score: Int, total: Int, onXp: (Int) -> Unit) -> Unit,
  modifier: Modifier = Modifier,
) {
  BackHandler(onBack = onExit)

  var currentIndex by remember(session) { mutableIntStateOf(0) }
  var selectedOption by remember(session, currentIndex) { mutableStateOf<Int?>(null) }
  val chosenAnswers = remember(session) { mutableStateListOf<Int>() }
  var showResults by remember(session) { mutableStateOf(false) }
  var earnedXp by remember(session) { mutableIntStateOf(0) }
  val extras = CurioThemeExtras.colors

  if (showResults) {
    val score = session.questions.indices.count { i -> chosenAnswers.getOrNull(i) == session.questions[i].correctIndex }
    val percent = if (session.questions.isEmpty()) 0 else (score * 100) / session.questions.size
    QuizResultsView(
      title = session.title,
      score = score,
      total = session.questions.size,
      percent = percent,
      earnedXp = earnedXp,
      questions = session.questions,
      chosenAnswers = chosenAnswers,
      onTryAgain = onRestart,
      onBackToStudio = onExit,
      modifier = modifier,
    )
    return
  }

  val question = session.questions[currentIndex]
  val progress = (currentIndex + 1).toFloat() / session.questions.size.toFloat()

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(rememberScrollState())
      .padding(horizontal = 20.dp, vertical = 14.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(
      modifier = Modifier
        .widthIn(max = 620.dp)
        .fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
      // Top Bar
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        IconButton(
          onClick = onExit,
          modifier = Modifier.testTag("quiz_exit_button"),
        ) {
          Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = stringResource(R.string.cd_back))
        }
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = session.title.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
          )
          Text(
            text = stringResource(R.string.quiz_question_format, currentIndex + 1, session.questions.size),
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
      }

      LinearProgressIndicator(
        progress = { progress },
        color = MaterialTheme.colorScheme.primary,
        trackColor = MaterialTheme.colorScheme.surfaceContainer,
        modifier = Modifier
          .fillMaxWidth()
          .height(6.dp)
          .clip(CircleShape),
      )

      // Question Card
      Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(22.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          val qColors = question.subject.colors()
          Surface(shape = RoundedCornerShape(8.dp), color = qColors.tint) {
            Text(
              text = question.subject.shortLabel.uppercase(),
              style = MaterialTheme.typography.labelSmall,
              color = qColors.accent,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
          Text(
            text = question.prompt,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface,
          )
        }
      }

      // Options
      Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        question.options.forEachIndexed { idx, option ->
          val answered = selectedOption != null
          val isChosen = selectedOption == idx
          val isRightOption = idx == question.correctIndex
          val bgColor = when {
            !answered -> MaterialTheme.colorScheme.surfaceContainerLowest
            isRightOption -> extras.successContainer
            isChosen -> MaterialTheme.colorScheme.errorContainer
            else -> MaterialTheme.colorScheme.surfaceContainerLowest
          }
          val borderColor = when {
            !answered -> MaterialTheme.colorScheme.outlineVariant
            isRightOption -> extras.success
            isChosen -> MaterialTheme.colorScheme.error
            else -> MaterialTheme.colorScheme.outlineVariant
          }

          Surface(
            shape = RoundedCornerShape(16.dp),
            color = bgColor,
            border = BorderStroke(if (isChosen || (answered && isRightOption)) 1.5.dp else 1.dp, borderColor),
            modifier = Modifier
              .fillMaxWidth()
              .clip(RoundedCornerShape(16.dp))
              .clickable(enabled = !answered) { selectedOption = idx }
              .testTag("quiz_option_$idx"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
              Text(
                text = ('A' + idx).toString(),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
              Text(
                text = option,
                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f),
              )
              if (answered && isRightOption) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = extras.success, modifier = Modifier.size(20.dp))
              } else if (answered && isChosen) {
                Icon(Icons.Rounded.Cancel, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(20.dp))
              }
            }
          }
        }
      }

      // Feedback banner & Next button
      AnimatedVisibility(visible = selectedOption != null, enter = fadeIn()) {
        val isCorrect = selectedOption == question.correctIndex
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
          Surface(
            shape = RoundedCornerShape(18.dp),
            color = if (isCorrect) extras.successContainer else MaterialTheme.colorScheme.errorContainer,
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(16.dp),
              verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Text(
                text = stringResource(if (isCorrect) R.string.quiz_correct else R.string.quiz_incorrect),
                style = MaterialTheme.typography.titleSmall,
                color = if (isCorrect) extras.success else MaterialTheme.colorScheme.error,
              )
              Text(
                text = question.explanation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }

          val isLast = currentIndex == session.questions.lastIndex
          Button(
            onClick = {
              val picked = selectedOption ?: return@Button
              chosenAnswers.add(picked)
              if (isLast) {
                val totalScore = session.questions.indices.count { i ->
                  chosenAnswers.getOrNull(i) == session.questions[i].correctIndex
                }
                onRecordAttempt(session.key, totalScore, session.questions.size) { xp ->
                  earnedXp = xp
                }
                showResults = true
              } else {
                currentIndex++
              }
            },
            shape = RoundedCornerShape(16.dp),
            contentPadding = PaddingValues(vertical = 15.dp),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("quiz_next_button"),
          ) {
            Text(
              text = stringResource(if (isLast) R.string.quiz_see_results else R.string.quiz_next_question),
              style = MaterialTheme.typography.labelLarge,
            )
            Spacer(modifier = Modifier.width(6.dp))
            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))
    }
  }
}

@Composable
private fun QuizResultsView(
  title: String,
  score: Int,
  total: Int,
  percent: Int,
  earnedXp: Int,
  questions: List<QuizQuestion>,
  chosenAnswers: List<Int>,
  onTryAgain: () -> Unit,
  onBackToStudio: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val extras = CurioThemeExtras.colors
  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(rememberScrollState())
      .padding(horizontal = 20.dp, vertical = 24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
  ) {
    Column(
      modifier = Modifier
        .widthIn(max = 620.dp)
        .fillMaxWidth(),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      Box(
        modifier = Modifier
          .size(84.dp)
          .clip(CircleShape)
          .background(MaterialTheme.colorScheme.tertiaryContainer),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Rounded.EmojiEvents,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.tertiary,
          modifier = Modifier.size(44.dp),
        )
      }

      Text(
        text = stringResource(R.string.quiz_result_title),
        style = MaterialTheme.typography.displaySmall,
        color = MaterialTheme.colorScheme.onBackground,
        textAlign = TextAlign.Center,
      )
      Text(
        text = "$title · $score / $total correct ($percent%)",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      if (earnedXp > 0) {
        Surface(
          shape = RoundedCornerShape(12.dp),
          color = extras.successContainer,
        ) {
          Text(
            text = "+$earnedXp XP Earned",
            style = MaterialTheme.typography.labelLarge,
            color = extras.success,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
          )
        }
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        OutlinedButton(
          onClick = onTryAgain,
          shape = RoundedCornerShape(16.dp),
          contentPadding = PaddingValues(vertical = 14.dp),
          modifier = Modifier
            .weight(1f)
            .testTag("quiz_try_again_button"),
        ) {
          Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
          Spacer(modifier = Modifier.width(6.dp))
          Text(stringResource(R.string.quiz_try_again))
        }
        Button(
          onClick = onBackToStudio,
          shape = RoundedCornerShape(16.dp),
          contentPadding = PaddingValues(vertical = 14.dp),
          modifier = Modifier
            .weight(1f)
            .testTag("quiz_back_studio_button"),
        ) {
          Text(stringResource(R.string.quiz_back_studio))
        }
      }

      // Explanation Review
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = stringResource(R.string.quiz_review_missed),
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onBackground,
        )
        questions.forEachIndexed { idx, q ->
          val picked = chosenAnswers.getOrNull(idx)
          val ok = picked == q.correctIndex
          Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            border = BorderStroke(1.dp, if (ok) extras.success.copy(alpha = 0.4f) else MaterialTheme.colorScheme.error.copy(alpha = 0.4f)),
            modifier = Modifier.fillMaxWidth(),
          ) {
            Column(
              modifier = Modifier.padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
              ) {
                Icon(
                  imageVector = if (ok) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                  contentDescription = null,
                  tint = if (ok) extras.success else MaterialTheme.colorScheme.error,
                  modifier = Modifier.size(16.dp),
                )
                Text(
                  text = q.prompt,
                  style = MaterialTheme.typography.titleSmall,
                  color = MaterialTheme.colorScheme.onSurface,
                )
              }
              Text(
                text = "Answer: ${q.options[q.correctIndex]}",
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                color = extras.success,
              )
              Text(
                text = q.explanation,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }
      Spacer(modifier = Modifier.height(16.dp))
    }
  }
}
