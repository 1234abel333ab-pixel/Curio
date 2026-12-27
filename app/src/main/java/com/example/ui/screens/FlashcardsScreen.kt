package com.example.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.FilterList
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CurriculumContent
import com.example.data.Flashcard
import com.example.data.SubjectId
import com.example.ui.CurioUiState
import com.example.ui.components.colors
import com.example.ui.theme.CurioThemeExtras

@Composable
fun FlashcardsScreen(
  uiState: CurioUiState,
  selectedSubject: SubjectId?,
  reviewOnly: Boolean,
  onSelectSubject: (SubjectId?) -> Unit,
  onToggleReviewOnly: () -> Unit,
  onRateCard: (cardId: String, mastered: Boolean) -> Unit,
  onResetDeck: (SubjectId?) -> Unit,
  modifier: Modifier = Modifier,
) {
  var shuffleSeed by remember { mutableIntStateOf(0) }
  var currentIndex by remember(selectedSubject, reviewOnly, shuffleSeed) { mutableIntStateOf(0) }
  var isFlipped by remember(selectedSubject, reviewOnly, shuffleSeed, currentIndex) { mutableStateOf(false) }

  val subjectDeck = remember(selectedSubject, shuffleSeed) {
    val base = CurriculumContent.flashcardsFor(selectedSubject)
    if (shuffleSeed == 0) base else base.shuffled(kotlin.random.Random(shuffleSeed))
  }

  val activeDeck = remember(subjectDeck, uiState.flashcardProgressMap, reviewOnly) {
    if (!reviewOnly) {
      subjectDeck
    } else {
      subjectDeck.filter { (uiState.flashcardProgressMap[it.id]?.masteryLevel ?: 0) < 1 }
    }
  }

  val masteredInSubject = subjectDeck.count {
    (uiState.flashcardProgressMap[it.id]?.masteryLevel ?: 0) >= 1
  }
  val progressFraction = if (subjectDeck.isEmpty()) 0f else {
    masteredInSubject.toFloat() / subjectDeck.size.toFloat()
  }

  val safeIndex = if (activeDeck.isEmpty()) 0 else currentIndex.coerceIn(0, activeDeck.lastIndex)
  val activeCard = activeDeck.getOrNull(safeIndex)

  Column(
    modifier = modifier
      .fillMaxSize()
      .background(MaterialTheme.colorScheme.background)
      .verticalScroll(rememberScrollState())
      .padding(horizontal = 20.dp, vertical = 16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    Column(
      modifier = Modifier
        .widthIn(max = 600.dp)
        .fillMaxWidth(),
      verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
      // Header
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = stringResource(R.string.cards_title),
            style = MaterialTheme.typography.displayMedium,
            color = MaterialTheme.colorScheme.onBackground,
          )
          Text(
            text = stringResource(R.string.cards_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        IconButton(
          onClick = { shuffleSeed++ },
          modifier = Modifier.testTag("cards_shuffle_button"),
        ) {
          Icon(
            imageVector = Icons.Rounded.Shuffle,
            contentDescription = stringResource(R.string.cards_shuffle),
            tint = MaterialTheme.colorScheme.primary,
          )
        }
      }

      // Subject & Review Filter Row
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        FilterChip(
          selected = reviewOnly,
          onClick = onToggleReviewOnly,
          leadingIcon = {
            Icon(
              imageVector = Icons.Rounded.FilterList,
              contentDescription = null,
              modifier = Modifier.size(16.dp),
            )
          },
          label = { Text(stringResource(R.string.cards_filter_review)) },
          shape = RoundedCornerShape(14.dp),
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.secondary,
            selectedLabelColor = MaterialTheme.colorScheme.onSecondary,
            selectedLeadingIconColor = MaterialTheme.colorScheme.onSecondary,
          ),
          modifier = Modifier.testTag("cards_filter_review_chip"),
        )
        FilterChip(
          selected = selectedSubject == null,
          onClick = { onSelectSubject(null) },
          label = { Text(stringResource(R.string.filter_all)) },
          shape = RoundedCornerShape(14.dp),
          colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.primary,
            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
          ),
          modifier = Modifier.testTag("cards_filter_all_chip"),
        )
        for (subject in SubjectId.entries) {
          FilterChip(
            selected = selectedSubject == subject,
            onClick = { onSelectSubject(if (selectedSubject == subject) null else subject) },
            label = { Text(subject.shortLabel) },
            shape = RoundedCornerShape(14.dp),
            colors = FilterChipDefaults.filterChipColors(
              selectedContainerColor = MaterialTheme.colorScheme.primary,
              selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
            ),
            modifier = Modifier.testTag("cards_filter_${subject.rawId}"),
          )
        }
      }

      // Mastery Progress Bar
      Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth(),
      ) {
        Column(
          modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text = stringResource(R.string.cards_mastered_count, masteredInSubject, subjectDeck.size),
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
            Text(
              text = "${(progressFraction * 100).toInt()}%",
              style = MaterialTheme.typography.titleSmall,
              color = MaterialTheme.colorScheme.primary,
            )
          }
          LinearProgressIndicator(
            progress = { progressFraction },
            color = CurioThemeExtras.colors.success,
            trackColor = MaterialTheme.colorScheme.surfaceContainer,
            modifier = Modifier
              .fillMaxWidth()
              .height(7.dp)
              .clip(CircleShape),
          )
        }
      }

      if (activeCard == null) {
        DeckCompleteCard(
          onPracticeAgain = {
            onResetDeck(selectedSubject)
            if (reviewOnly) onToggleReviewOnly()
            currentIndex = 0
            isFlipped = false
          },
        )
      } else {
        // Position indicator
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically,
        ) {
          Text(
            text = "Card ${safeIndex + 1} of ${activeDeck.size}",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
          val alreadyMastered = (uiState.flashcardProgressMap[activeCard.id]?.masteryLevel ?: 0) >= 1
          if (alreadyMastered) {
            Surface(
              shape = RoundedCornerShape(8.dp),
              color = CurioThemeExtras.colors.successContainer,
            ) {
              Text(
                text = "MASTERED",
                style = MaterialTheme.typography.labelSmall,
                color = CurioThemeExtras.colors.success,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
              )
            }
          }
        }

        // 3D Flip Flashcard
        FlipFlashcard(
          card = activeCard,
          isFlipped = isFlipped,
          onFlip = { isFlipped = !isFlipped },
          modifier = Modifier
            .fillMaxWidth()
            .height(310.dp),
        )

        // Rating Actions
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          OutlinedButton(
            onClick = {
              onRateCard(activeCard.id, false)
              isFlipped = false
              currentIndex = if (activeDeck.size > 1) (safeIndex + 1) % activeDeck.size else 0
            },
            shape = RoundedCornerShape(16.dp),
            contentPadding = PaddingValues(vertical = 15.dp),
            modifier = Modifier
              .weight(1f)
              .testTag("cards_again_button"),
          ) {
            Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(stringResource(R.string.cards_again), style = MaterialTheme.typography.labelLarge)
          }

          Button(
            onClick = {
              onRateCard(activeCard.id, true)
              isFlipped = false
              if (!reviewOnly && activeDeck.size > 1) {
                currentIndex = (safeIndex + 1) % activeDeck.size
              } else {
                currentIndex = 0
              }
            },
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
            contentPadding = PaddingValues(vertical = 15.dp),
            modifier = Modifier
              .weight(1f)
              .testTag("cards_got_it_button"),
          ) {
            Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text(stringResource(R.string.cards_got_it), style = MaterialTheme.typography.labelLarge)
          }
        }
      }

      Spacer(modifier = Modifier.height(16.dp))
    }
  }
}

@Composable
private fun FlipFlashcard(
  card: Flashcard,
  isFlipped: Boolean,
  onFlip: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val rotation by animateFloatAsState(
    targetValue = if (isFlipped) 180f else 0f,
    animationSpec = spring(
      dampingRatio = Spring.DampingRatioLowBouncy,
      stiffness = Spring.StiffnessMediumLow,
    ),
    label = "flashcard_flip",
  )
  val density = LocalDensity.current.density
  val sColors = card.subject.colors()

  Surface(
    shape = RoundedCornerShape(26.dp),
    shadowElevation = 3.dp,
    color = if (rotation <= 90f) {
      MaterialTheme.colorScheme.surfaceContainerLowest
    } else {
      sColors.tint
    },
    border = BorderStroke(
      width = 1.5.dp,
      color = if (rotation <= 90f) MaterialTheme.colorScheme.outlineVariant else sColors.accent.copy(alpha = 0.4f),
    ),
    modifier = modifier
      .graphicsLayer {
        rotationY = rotation
        cameraDistance = 12f * density
      }
      .clip(RoundedCornerShape(26.dp))
      .clickable(onClick = onFlip)
      .testTag("flashcard_surface"),
  ) {
    if (rotation <= 90f) {
      // Front Face
      Column(
        modifier = Modifier
          .fillMaxSize()
          .padding(26.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
      ) {
        Surface(
          shape = RoundedCornerShape(10.dp),
          color = sColors.tint,
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            Icon(sColors.icon, contentDescription = null, tint = sColors.accent, modifier = Modifier.size(15.dp))
            Text(
              text = card.subject.shortLabel.uppercase(),
              style = MaterialTheme.typography.labelSmall,
              color = sColors.accent,
            )
          }
        }

        Text(
          text = card.prompt,
          style = MaterialTheme.typography.displaySmall,
          color = MaterialTheme.colorScheme.onSurface,
          textAlign = TextAlign.Center,
        )

        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Rounded.TouchApp,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = stringResource(R.string.cards_tap_to_reveal),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    } else {
      // Back Face (un-mirrored with rotationY = 180f)
      Column(
        modifier = Modifier
          .fillMaxSize()
          .graphicsLayer { rotationY = 180f }
          .padding(26.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = card.prompt.uppercase(),
          style = MaterialTheme.typography.labelSmall,
          color = sColors.accent,
          textAlign = TextAlign.Center,
        )

        Column(
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Text(
            text = card.answer,
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
          )

          Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLowest.copy(alpha = 0.85f),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector = Icons.Rounded.Lightbulb,
                contentDescription = null,
                tint = sColors.accent,
                modifier = Modifier.size(16.dp),
              )
              Text(
                text = card.memoryHook,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
              )
            }
          }
        }

        Text(
          text = stringResource(R.string.cards_tap_to_question),
          style = MaterialTheme.typography.labelSmall,
          color = sColors.accent.copy(alpha = 0.8f),
        )
      }
    }
  }
}

@Composable
private fun DeckCompleteCard(onPracticeAgain: () -> Unit) {
  Surface(
    shape = RoundedCornerShape(26.dp),
    color = MaterialTheme.colorScheme.surfaceContainerLowest,
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    modifier = Modifier
      .fillMaxWidth()
      .padding(vertical = 12.dp),
  ) {
    Column(
      modifier = Modifier.padding(32.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Box(
        modifier = Modifier
          .size(72.dp)
          .clip(CircleShape)
          .background(CurioThemeExtras.colors.successContainer),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Rounded.Verified,
          contentDescription = null,
          tint = CurioThemeExtras.colors.success,
          modifier = Modifier.size(36.dp),
        )
      }
      Text(
        text = stringResource(R.string.cards_all_done_title),
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      Text(
        text = stringResource(R.string.cards_all_done_body),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center,
      )
      Spacer(modifier = Modifier.height(6.dp))
      Button(
        onClick = onPracticeAgain,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.testTag("cards_reset_deck_button"),
      ) {
        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(stringResource(R.string.cards_reset_deck))
      }
    }
  }
}
