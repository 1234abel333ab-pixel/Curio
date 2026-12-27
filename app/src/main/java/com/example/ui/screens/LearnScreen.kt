package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumContent
import com.example.data.Lesson
import com.example.data.LessonProgressEntity
import com.example.data.SubjectId
import com.example.ui.CurioUiState
import com.example.ui.components.HeroLearnArtwork
import com.example.ui.components.SubjectArtwork
import com.example.ui.components.colors
import com.example.ui.theme.CurioThemeExtras

@Composable
fun LearnScreen(
  uiState: CurioUiState,
  selectedSubject: SubjectId?,
  searchQuery: String,
  onSelectSubject: (SubjectId?) -> Unit,
  onSearchQueryChange: (String) -> Unit,
  onOpenLesson: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  val filteredLessons = remember(selectedSubject, searchQuery) {
    val q = searchQuery.trim().lowercase()
    CurriculumContent.lessons.filter { lesson ->
      val matchesSubject = selectedSubject == null || lesson.subject == selectedSubject
      val matchesQuery = q.isEmpty() ||
        lesson.title.lowercase().contains(q) ||
        lesson.subtitle.lowercase().contains(q) ||
        lesson.subject.label.lowercase().contains(q)
      matchesSubject && matchesQuery
    }
  }

  BoxWithConstraints(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background),
  ) {
    val useTwoColumns = maxWidth >= 600.dp

    LazyColumn(
      modifier = Modifier
        .fillMaxSize()
        .testTag("learn_feed"),
      contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 32.dp),
      verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
      // Masthead
      item {
        EditorialMasthead()
      }

      // Featured Hero Banner
      item {
        FeaturedHeroCard(
          lesson = uiState.featuredLesson,
          isResume = uiState.featuredIsResume,
          onOpenLesson = { onOpenLesson(uiState.featuredLesson.id) },
        )
      }

      // Quick Stats Row
      item {
        StatsStrip(
          streakDays = uiState.streakDays,
          totalXp = uiState.totalXp,
          completedLessons = uiState.completedLessonsCount,
          totalLessons = uiState.totalLessonsCount,
        )
      }

      // Search Input
      item {
        OutlinedTextField(
          value = searchQuery,
          onValueChange = onSearchQueryChange,
          placeholder = {
            Text(
              text = stringResource(R.string.search_placeholder),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          },
          leadingIcon = {
            Icon(
              imageVector = Icons.Rounded.Search,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
          },
          trailingIcon = {
            AnimatedVisibility(visible = searchQuery.isNotEmpty(), enter = fadeIn(), exit = fadeOut()) {
              IconButton(
                onClick = { onSearchQueryChange("") },
                modifier = Modifier.testTag("clear_search_button"),
              ) {
                Icon(
                  imageVector = Icons.Rounded.Close,
                  contentDescription = stringResource(R.string.clear_search),
                )
              }
            }
          },
          singleLine = true,
          shape = RoundedCornerShape(16.dp),
          colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
          ),
          modifier = Modifier
            .fillMaxWidth()
            .testTag("search_lessons_input"),
        )
      }

      // Explore Subjects Header + Filter Chips
      item {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          Text(
            text = stringResource(R.string.section_subjects),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
          )
          SubjectFilterRow(
            selectedSubject = selectedSubject,
            onSelectSubject = onSelectSubject,
          )
        }
      }

      // Lessons list or empty state
      if (filteredLessons.isEmpty()) {
        item {
          EmptyLessonsState()
        }
      } else if (useTwoColumns) {
        val rows = filteredLessons.chunked(2)
        items(rows, key = { pair -> pair.joinToString("-") { it.id } }) { pair ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
          ) {
            for (lesson in pair) {
              LessonCard(
                lesson = lesson,
                progress = uiState.lessonProgressMap[lesson.id],
                onClick = { onOpenLesson(lesson.id) },
                modifier = Modifier.weight(1f),
              )
            }
            if (pair.size == 1) {
              Spacer(modifier = Modifier.weight(1f))
            }
          }
        }
      } else {
        items(filteredLessons, key = { it.id }) { lesson ->
          LessonCard(
            lesson = lesson,
            progress = uiState.lessonProgressMap[lesson.id],
            onClick = { onOpenLesson(lesson.id) },
            modifier = Modifier.fillMaxWidth(),
          )
        }
      }
    }
  }
}

@Composable
private fun EditorialMasthead() {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(top = 4.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.Bottom,
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
      Text(
        text = stringResource(R.string.greeting_subtitle),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.secondary,
      )
      Text(
        text = stringResource(R.string.app_name),
        style = MaterialTheme.typography.displayLarge,
        color = MaterialTheme.colorScheme.onBackground,
      )
    }
    Surface(
      shape = CircleShape,
      color = MaterialTheme.colorScheme.primaryContainer,
    ) {
      Icon(
        imageVector = Icons.Rounded.MenuBook,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onPrimaryContainer,
        modifier = Modifier
          .padding(12.dp)
          .size(22.dp),
      )
    }
  }
}

@Composable
private fun FeaturedHeroCard(
  lesson: Lesson,
  isResume: Boolean,
  onOpenLesson: () -> Unit,
) {
  Surface(
    shape = RoundedCornerShape(24.dp),
    color = Color(0xFF265E51),
    shadowElevation = 4.dp,
    modifier = Modifier
      .fillMaxWidth()
      .height(216.dp)
      .clip(RoundedCornerShape(24.dp))
      .clickable(onClick = onOpenLesson)
      .testTag("featured_hero_card"),
  ) {
    Box(modifier = Modifier.fillMaxSize()) {
      HeroLearnArtwork(modifier = Modifier.fillMaxSize())

      // Smooth editorial scrim ensuring high contrast text on the left
      Box(
        modifier = Modifier
          .fillMaxSize()
          .background(
            Brush.horizontalGradient(
              colorStops = arrayOf(
                0f to Color(0xFF1A4339).copy(alpha = 0.96f),
                0.56f to Color(0xFF1E4B40).copy(alpha = 0.86f),
                0.85f to Color(0xFF265E51).copy(alpha = 0.25f),
                1f to Color.Transparent,
              )
            )
          )
      )

      Column(
        modifier = Modifier
          .fillMaxSize()
          .padding(22.dp),
        verticalArrangement = Arrangement.SpaceBetween,
      ) {
        Column(
          modifier = Modifier.fillMaxWidth(0.72f),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Text(
            text = stringResource(if (isResume) R.string.hero_continue_label else R.string.hero_start_label),
            style = MaterialTheme.typography.labelSmall,
            color = Color(0xFFF6D58E),
          )
          Text(
            text = lesson.title,
            style = MaterialTheme.typography.headlineLarge,
            color = Color(0xFFFAF8F3),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
          Text(
            text = "${lesson.subject.shortLabel} · ${lesson.minutes} min · +${lesson.xpReward} XP",
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFFD7EAE3),
          )
        }

        Button(
          onClick = onOpenLesson,
          shape = RoundedCornerShape(14.dp),
          colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFFAF8F3),
            contentColor = Color(0xFF1B3F36),
          ),
          contentPadding = PaddingValues(horizontal = 18.dp, vertical = 10.dp),
          modifier = Modifier.testTag("hero_cta_button"),
        ) {
          Text(
            text = stringResource(if (isResume) R.string.hero_cta_resume else R.string.hero_cta_start),
            style = MaterialTheme.typography.labelLarge,
          )
          Spacer(modifier = Modifier.width(6.dp))
          Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun StatsStrip(
  streakDays: Int,
  totalXp: Int,
  completedLessons: Int,
  totalLessons: Int,
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.spacedBy(10.dp),
  ) {
    StatCard(
      icon = Icons.Rounded.LocalFireDepartment,
      iconTint = MaterialTheme.colorScheme.secondary,
      containerTint = MaterialTheme.colorScheme.secondaryContainer,
      value = "${streakDays}d",
      label = stringResource(R.string.stat_streak),
      modifier = Modifier.weight(1f),
    )
    StatCard(
      icon = Icons.Rounded.Bolt,
      iconTint = MaterialTheme.colorScheme.tertiary,
      containerTint = MaterialTheme.colorScheme.tertiaryContainer,
      value = "$totalXp",
      label = stringResource(R.string.stat_xp),
      modifier = Modifier.weight(1f),
    )
    StatCard(
      icon = Icons.Rounded.CheckCircle,
      iconTint = MaterialTheme.colorScheme.primary,
      containerTint = MaterialTheme.colorScheme.primaryContainer,
      value = "$completedLessons/$totalLessons",
      label = stringResource(R.string.stat_mastered),
      modifier = Modifier.weight(1f),
    )
  }
}

@Composable
private fun StatCard(
  icon: ImageVector,
  iconTint: Color,
  containerTint: Color,
  value: String,
  label: String,
  modifier: Modifier = Modifier,
) {
  Surface(
    modifier = modifier,
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Box(
        modifier = Modifier
          .size(34.dp)
          .clip(CircleShape)
          .background(containerTint),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = iconTint,
          modifier = Modifier.size(18.dp),
        )
      }
      Column {
        Text(
          text = value,
          style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = label,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 1,
        )
      }
    }
  }
}

@Composable
private fun SubjectFilterRow(
  selectedSubject: SubjectId?,
  onSelectSubject: (SubjectId?) -> Unit,
) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .horizontalScroll(rememberScrollState()),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    FilterChip(
      selected = selectedSubject == null,
      onClick = { onSelectSubject(null) },
      label = { Text(stringResource(R.string.filter_all)) },
      shape = RoundedCornerShape(14.dp),
      colors = FilterChipDefaults.filterChipColors(
        selectedContainerColor = MaterialTheme.colorScheme.primary,
        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
      ),
      modifier = Modifier.testTag("filter_chip_all"),
    )
    for (subject in SubjectId.entries) {
      val sColors = subject.colors()
      FilterChip(
        selected = selectedSubject == subject,
        onClick = { onSelectSubject(if (selectedSubject == subject) null else subject) },
        leadingIcon = {
          Icon(
            imageVector = sColors.icon,
            contentDescription = null,
            tint = if (selectedSubject == subject) MaterialTheme.colorScheme.onPrimary else sColors.accent,
            modifier = Modifier.size(16.dp),
          )
        },
        label = { Text(subject.shortLabel) },
        shape = RoundedCornerShape(14.dp),
        colors = FilterChipDefaults.filterChipColors(
          selectedContainerColor = MaterialTheme.colorScheme.primary,
          selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
        ),
        modifier = Modifier.testTag("filter_chip_${subject.rawId}"),
      )
    }
  }
}

@Composable
private fun LessonCard(
  lesson: Lesson,
  progress: LessonProgressEntity?,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val sColors = lesson.subject.colors()
  val isCompleted = progress?.completed == true
  val fraction = when {
    isCompleted -> 1f
    progress != null && lesson.steps.isNotEmpty() -> (progress.currentStep.toFloat() / lesson.steps.size.toFloat()).coerceIn(0f, 0.95f)
    else -> 0f
  }

  Surface(
    shape = RoundedCornerShape(22.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    shadowElevation = 1.dp,
    modifier = modifier
      .clip(RoundedCornerShape(22.dp))
      .clickable(onClick = onClick)
      .testTag("lesson_card_${lesson.id}"),
  ) {
    Column {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .height(142.dp),
      ) {
        SubjectArtwork(
          subject = lesson.subject,
          modifier = Modifier.fillMaxSize(),
        )

        // Subtle subject tag top-left
        Surface(
          shape = RoundedCornerShape(10.dp),
          color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.94f),
          modifier = Modifier
            .align(Alignment.TopStart)
            .padding(12.dp),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
          ) {
            Icon(
              imageVector = sColors.icon,
              contentDescription = null,
              tint = sColors.accent,
              modifier = Modifier.size(14.dp),
            )
            Text(
              text = lesson.subject.shortLabel,
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.onSurface,
            )
          }
        }

        // Completed badge top-right
        if (isCompleted) {
          Surface(
            shape = CircleShape,
            color = CurioThemeExtras.colors.success,
            modifier = Modifier
              .align(Alignment.TopEnd)
              .padding(12.dp),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.CheckCircle,
                contentDescription = stringResource(R.string.lesson_completed_badge),
                tint = Color.White,
                modifier = Modifier.size(14.dp),
              )
              Text(
                text = stringResource(R.string.lesson_completed_badge),
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
              )
            }
          }
        }
      }

      Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Text(
          text = lesson.title,
          style = MaterialTheme.typography.headlineSmall,
          color = MaterialTheme.colorScheme.onSurface,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )
        Text(
          text = lesson.subtitle,
          style = MaterialTheme.typography.bodyMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
          maxLines = 2,
          overflow = TextOverflow.Ellipsis,
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Schedule,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(14.dp),
              )
              Text(
                text = "${lesson.minutes} min",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
            Text(
              text = lesson.difficulty,
              style = MaterialTheme.typography.bodySmall,
              color = sColors.accent,
              fontWeight = FontWeight.SemiBold,
            )
          }

          Surface(
            shape = RoundedCornerShape(8.dp),
            color = sColors.tint,
          ) {
            Text(
              text = "+${lesson.xpReward} XP",
              style = MaterialTheme.typography.labelSmall,
              color = sColors.accent,
              modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            )
          }
        }

        if (fraction > 0f) {
          Spacer(modifier = Modifier.height(4.dp))
          LinearProgressIndicator(
            progress = { fraction },
            color = if (isCompleted) CurioThemeExtras.colors.success else sColors.accent,
            trackColor = MaterialTheme.colorScheme.surfaceContainer,
            modifier = Modifier
              .fillMaxWidth()
              .height(6.dp)
              .clip(CircleShape),
          )
        }
      }
    }
  }
}

@Composable
private fun EmptyLessonsState() {
  Surface(
    shape = RoundedCornerShape(20.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLow,
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 12.dp),
  ) {
    Column(
      modifier = Modifier.padding(28.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Icon(
        imageVector = Icons.Rounded.SearchOff,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.size(36.dp),
      )
      Text(
        text = stringResource(R.string.empty_search_title),
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = stringResource(R.string.empty_search_body),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )
    }
  }
}
