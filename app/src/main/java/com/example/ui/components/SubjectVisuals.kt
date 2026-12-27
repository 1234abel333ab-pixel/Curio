package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Public
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import com.example.R
import com.example.data.SubjectId
import com.example.ui.theme.CurioThemeExtras
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

data class SubjectColors(
  val accent: Color,
  val tint: Color,
  val icon: ImageVector,
)

@Composable
fun SubjectId.colors(): SubjectColors {
  val extras = CurioThemeExtras.colors
  return when (this) {
    SubjectId.SCIENCE -> SubjectColors(extras.scienceAccent, extras.scienceTint, Icons.Rounded.AutoAwesome)
    SubjectId.HISTORY -> SubjectColors(extras.historyAccent, extras.historyTint, Icons.Rounded.HistoryEdu)
    SubjectId.LOGIC -> SubjectColors(extras.logicAccent, extras.logicTint, Icons.Rounded.Functions)
    SubjectId.ARTS -> SubjectColors(extras.artsAccent, extras.artsTint, Icons.Rounded.Palette)
  }
}

fun SubjectId.drawableRes(): Int? = when (this) {
  SubjectId.SCIENCE -> R.drawable.img_topic_science
  SubjectId.HISTORY -> R.drawable.img_topic_history
  SubjectId.LOGIC -> null // Rendered with custom golden-spiral geometric Canvas art
  SubjectId.ARTS -> R.drawable.img_topic_arts
}

@Composable
fun HeroLearnArtwork(
  modifier: Modifier = Modifier,
) {
  val previewPainter = if (LocalInspectionMode.current) {
    painterResource(R.drawable.img_hero_learn)
  } else {
    null
  }
  AsyncImage(
    model = R.drawable.img_hero_learn,
    contentDescription = null,
    placeholder = previewPainter,
    error = previewPainter,
    contentScale = ContentScale.Crop,
    modifier = modifier,
  )
}

@Composable
fun SubjectArtwork(
  subject: SubjectId,
  modifier: Modifier = Modifier,
) {
  val resId = subject.drawableRes()
  if (resId != null) {
    val previewPainter = if (LocalInspectionMode.current) {
      painterResource(resId)
    } else {
      null
    }
    Box(modifier = modifier.background(subject.colors().tint)) {
      AsyncImage(
        model = resId,
        contentDescription = subject.label,
        placeholder = previewPainter,
        error = previewPainter,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize(),
      )
    }
  } else {
    // Bespoke editorial geometric Canvas artwork for Math & Logic
    LogicGeometricCanvas(modifier = modifier)
  }
}

@Composable
fun LogicGeometricCanvas(modifier: Modifier = Modifier) {
  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height

    // Slate cobalt gouache-like backdrop
    drawRect(
      brush = Brush.linearGradient(
        colors = listOf(Color(0xFF2B4B66), Color(0xFF3A6484), Color(0xFF213C54)),
        start = Offset(0f, 0f),
        end = Offset(w, h),
      )
    )

    // Subtle warm paper grid lines
    val gridColor = Color(0xFFF6EEDB).copy(alpha = 0.08f)
    val step = minOf(w, h) / 6f
    var x = step
    while (x < w) {
      drawLine(gridColor, Offset(x, 0f), Offset(x, h), strokeWidth = 1.5f)
      x += step
    }
    var y = step
    while (y < h) {
      drawLine(gridColor, Offset(0f, y), Offset(w, y), strokeWidth = 1.5f)
      y += step
    }

    // Terracotta accent block
    drawRoundRect(
      color = Color(0xFFC85432).copy(alpha = 0.82f),
      topLeft = Offset(w * 0.09f, h * 0.62f),
      size = Size(w * 0.2f, h * 0.22f),
      cornerRadius = CornerRadius(12f, 12f),
    )

    // Golden Fibonacci rectangle & spiral
    val rx = w * 0.24f
    val ry = h * 0.14f
    val rw = w * 0.62f
    val rh = h * 0.72f
    drawRoundRect(
      color = Color(0xFFF6EEDB).copy(alpha = 0.14f),
      topLeft = Offset(rx, ry),
      size = Size(rw, rh),
      cornerRadius = CornerRadius(14f, 14f),
    )
    drawRoundRect(
      color = Color(0xFFEBC063).copy(alpha = 0.65f),
      topLeft = Offset(rx, ry),
      size = Size(rw, rh),
      cornerRadius = CornerRadius(14f, 14f),
      style = Stroke(width = 2.5f),
    )

    // Logarithmic spiral path
    val center = Offset(w * 0.57f, h * 0.52f)
    val maxR = minOf(w, h) * 0.42f
    val path = Path()
    val turns = 2.35
    val segments = 90
    for (i in 0..segments) {
      val t = i.toDouble() / segments
      val angle = t * turns * 2.0 * PI
      val radius = maxR * t * t
      val px = center.x + (radius * cos(angle)).toFloat()
      val py = center.y + (radius * sin(angle)).toFloat()
      if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
    }
    drawPath(
      path = path,
      color = Color(0xFFEBC063),
      style = Stroke(width = 4.5f, cap = StrokeCap.Round),
    )

    // Orbit dots & cream focal circle
    drawCircle(
      color = Color(0xFFFAF6EC),
      radius = minOf(w, h) * 0.08f,
      center = Offset(w * 0.24f, h * 0.28f),
    )
    drawCircle(
      color = Color(0xFFEBC063),
      radius = minOf(w, h) * 0.032f,
      center = center,
    )
    drawCircle(
      color = Color(0xFFFAF6EC).copy(alpha = 0.7f),
      radius = minOf(w, h) * 0.025f,
      center = Offset(w * 0.78f, h * 0.25f),
    )
  }
}

fun subjectIconForMixed(): ImageVector = Icons.Rounded.Public
