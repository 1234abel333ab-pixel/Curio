package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val CurioDarkColorScheme = darkColorScheme(
  primary = CurioDarkTeal,
  onPrimary = CurioDarkOnTeal,
  primaryContainer = CurioDarkTealContainer,
  onPrimaryContainer = CurioDarkOnTealContainer,
  secondary = CurioDarkTerracotta,
  onSecondary = CurioDarkOnTerracotta,
  secondaryContainer = CurioDarkTerracottaContainer,
  onSecondaryContainer = CurioDarkOnTerracottaContainer,
  tertiary = CurioDarkOchre,
  onTertiary = CurioDarkOnOchre,
  tertiaryContainer = CurioDarkOchreContainer,
  onTertiaryContainer = CurioDarkOnOchreContainer,
  background = CurioDarkBackground,
  onBackground = CurioDarkInk,
  surface = CurioDarkBackground,
  onSurface = CurioDarkInk,
  surfaceVariant = CurioDarkSurfaceContainer,
  onSurfaceVariant = CurioDarkInkMuted,
  surfaceContainerLowest = CurioDarkSurfaceLowest,
  surfaceContainerLow = CurioDarkSurfaceLow,
  surfaceContainer = CurioDarkSurfaceContainer,
  surfaceContainerHigh = CurioDarkSurfaceHigh,
  surfaceContainerHighest = CurioDarkSurfaceHigh,
  outline = CurioDarkOutline,
  outlineVariant = CurioDarkOutlineVariant,
  error = CurioDarkError,
  onError = Color(0xFF3E0A08),
  errorContainer = CurioDarkErrorContainer,
  onErrorContainer = Color(0xFFFFDAD6),
)

private val CurioLightColorScheme = lightColorScheme(
  primary = CurioTealPrimary,
  onPrimary = CurioOnTealPrimary,
  primaryContainer = CurioTealContainer,
  onPrimaryContainer = CurioOnTealContainer,
  secondary = CurioTerracotta,
  onSecondary = CurioOnTerracotta,
  secondaryContainer = CurioTerracottaContainer,
  onSecondaryContainer = CurioOnTerracottaContainer,
  tertiary = CurioOchre,
  onTertiary = CurioOnOchre,
  tertiaryContainer = CurioOchreContainer,
  onTertiaryContainer = CurioOnOchreContainer,
  background = CurioIvoryBackground,
  onBackground = CurioInk,
  surface = CurioIvoryBackground,
  onSurface = CurioInk,
  surfaceVariant = CurioSurfaceContainer,
  onSurfaceVariant = CurioInkMuted,
  surfaceContainerLowest = CurioSurfaceLowest,
  surfaceContainerLow = CurioSurfaceLow,
  surfaceContainer = CurioSurfaceContainer,
  surfaceContainerHigh = CurioSurfaceHigh,
  surfaceContainerHighest = CurioSurfaceHigh,
  outline = CurioOutline,
  outlineVariant = CurioOutlineVariant,
  error = CurioError,
  onError = Color.White,
  errorContainer = CurioErrorContainer,
  onErrorContainer = Color(0xFF410E0B),
)

val CurioShapes = Shapes(
  small = RoundedCornerShape(10.dp),
  medium = RoundedCornerShape(16.dp),
  large = RoundedCornerShape(22.dp),
  extraLarge = RoundedCornerShape(28.dp),
)

data class CurioExtraColors(
  val isDark: Boolean,
  val success: Color,
  val successContainer: Color,
  val scienceAccent: Color,
  val scienceTint: Color,
  val historyAccent: Color,
  val historyTint: Color,
  val logicAccent: Color,
  val logicTint: Color,
  val artsAccent: Color,
  val artsTint: Color,
)

val LocalCurioColors = staticCompositionLocalOf {
  CurioExtraColors(
    isDark = false,
    success = CurioSuccess,
    successContainer = CurioSuccessContainer,
    scienceAccent = SubjectPalette.ScienceLight,
    scienceTint = SubjectPalette.ScienceTintLight,
    historyAccent = SubjectPalette.HistoryLight,
    historyTint = SubjectPalette.HistoryTintLight,
    logicAccent = SubjectPalette.LogicLight,
    logicTint = SubjectPalette.LogicTintLight,
    artsAccent = SubjectPalette.ArtsLight,
    artsTint = SubjectPalette.ArtsTintLight,
  )
}

@Composable
fun CurioTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) CurioDarkColorScheme else CurioLightColorScheme
  val extraColors = if (darkTheme) {
    CurioExtraColors(
      isDark = true,
      success = CurioDarkSuccess,
      successContainer = CurioDarkSuccessContainer,
      scienceAccent = SubjectPalette.ScienceDark,
      scienceTint = SubjectPalette.ScienceTintDark,
      historyAccent = SubjectPalette.HistoryDark,
      historyTint = SubjectPalette.HistoryTintDark,
      logicAccent = SubjectPalette.LogicDark,
      logicTint = SubjectPalette.LogicTintDark,
      artsAccent = SubjectPalette.ArtsDark,
      artsTint = SubjectPalette.ArtsTintDark,
    )
  } else {
    CurioExtraColors(
      isDark = false,
      success = CurioSuccess,
      successContainer = CurioSuccessContainer,
      scienceAccent = SubjectPalette.ScienceLight,
      scienceTint = SubjectPalette.ScienceTintLight,
      historyAccent = SubjectPalette.HistoryLight,
      historyTint = SubjectPalette.HistoryTintLight,
      logicAccent = SubjectPalette.LogicLight,
      logicTint = SubjectPalette.LogicTintLight,
      artsAccent = SubjectPalette.ArtsLight,
      artsTint = SubjectPalette.ArtsTintLight,
    )
  }

  CompositionLocalProvider(LocalCurioColors provides extraColors) {
    MaterialTheme(
      colorScheme = colorScheme,
      typography = CurioTypography,
      shapes = CurioShapes,
      content = content,
    )
  }
}

object CurioThemeExtras {
  val colors: CurioExtraColors
    @Composable get() = LocalCurioColors.current
}
