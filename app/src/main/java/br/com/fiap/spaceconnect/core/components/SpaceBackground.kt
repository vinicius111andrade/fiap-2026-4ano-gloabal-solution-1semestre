package br.com.fiap.spaceconnect.core.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope

@Composable
fun SpaceBackground(content: @Composable BoxScope.() -> Unit) {
    val transition = rememberInfiniteTransition(label = "space-bg")
    val drift by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 16000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "star-drift"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF07111F),
                        Color(0xFF0C1D32),
                        Color(0xFF111827)
                    )
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawStars(drift)
            drawPlanetGlow(drift)
        }
        CompositionLocalProvider(LocalContentColor provides MaterialTheme.colorScheme.onBackground) {
            Box(modifier = Modifier.fillMaxSize().safeDrawingPadding()) {
                content()
            }
        }
    }
}

private fun DrawScope.drawStars(drift: Float) {
    val stars = listOf(
        Offset(0.08f, 0.12f), Offset(0.22f, 0.21f), Offset(0.38f, 0.08f),
        Offset(0.74f, 0.16f), Offset(0.91f, 0.28f), Offset(0.16f, 0.45f),
        Offset(0.47f, 0.38f), Offset(0.83f, 0.52f), Offset(0.30f, 0.70f),
        Offset(0.62f, 0.78f), Offset(0.88f, 0.86f), Offset(0.12f, 0.88f)
    )
    stars.forEachIndexed { index, point ->
        val y = ((point.y + drift * (0.04f + index * 0.001f)) % 1f) * size.height
        val alpha = 0.35f + ((index % 4) * 0.13f)
        drawCircle(
            color = Color.White.copy(alpha = alpha),
            radius = 1.3f + (index % 3),
            center = Offset(point.x * size.width, y)
        )
    }
}

private fun DrawScope.drawPlanetGlow(drift: Float) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(Color(0x6635D6FF), Color.Transparent),
            center = Offset(size.width * (0.85f - drift * 0.05f), size.height * 0.12f),
            radius = size.minDimension * 0.38f
        ),
        radius = size.minDimension * 0.38f,
        center = Offset(size.width * (0.85f - drift * 0.05f), size.height * 0.12f)
    )
}
