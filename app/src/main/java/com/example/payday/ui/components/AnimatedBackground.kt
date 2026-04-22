package com.example.payday.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.payday.ui.theme.*

@Composable
fun AnimatedBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val isDarkTheme = MaterialTheme.colorScheme.surface == Color(0xFF121212)

    val gradientBrush = Brush.verticalGradient(
        colors = if (isDarkTheme) {
            listOf(GradientStartDark, GradientEndDark)
        } else {
            listOf(GradientStartLight, GradientEndLight)
        },
    )

    Box(modifier = modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(gradientBrush),
        )

        DecorativeCircles()

        content()
    }
}

@Composable
private fun DecorativeCircles() {
    val infiniteTransition = rememberInfiniteTransition(label = "decorative")

    val scale1 by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "scale1",
    )

    val scale2 by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.3f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse,
            initialStartOffset = StartOffset(1000),
        ),
        label = "scale2",
    )

    val scale3 by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3500, easing = EaseInOutSine),
            repeatMode = RepeatMode.Reverse,
            initialStartOffset = StartOffset(500),
        ),
        label = "scale3",
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .offset(x = (-50).dp, y = (-50).dp)
                .scale(scale1)
                .background(
                    color = DecorativeCircleColor1,
                    shape = CircleShape,
                )
                .blur(50.dp),
        )

        Box(
            modifier = Modifier
                .size(250.dp)
                .align(androidx.compose.ui.Alignment.BottomEnd)
                .offset(x = 50.dp, y = 50.dp)
                .scale(scale2)
                .background(
                    color = DecorativeCircleColor2,
                    shape = CircleShape,
                )
                .blur(60.dp),
        )

        Box(
            modifier = Modifier
                .size(180.dp)
                .align(androidx.compose.ui.Alignment.CenterEnd)
                .offset(x = 30.dp)
                .scale(scale3)
                .background(
                    color = DecorativeCircleColor3,
                    shape = CircleShape,
                )
                .blur(45.dp),
        )
    }
}
