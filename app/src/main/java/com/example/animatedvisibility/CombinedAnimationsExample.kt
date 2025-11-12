package com.example.animatedvisibility

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun CombinedAnimationsExample() {

    var expanded by remember { mutableStateOf(false) }

    var buttonVisible by remember { mutableStateOf(true) }

    var darkMode by remember { mutableStateOf(false) }

    val boxColor by animateColorAsState(
        targetValue = if (expanded) Color(0xFF80CBC4) else Color(0xFF1976D2),
        animationSpec = tween(durationMillis = 700)
    )

    val boxSize by animateDpAsState(
        targetValue = if (expanded) 150.dp else 80.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy)
    )

    AnimatedContent(
        targetState = darkMode,
        transitionSpec = {
            fadeIn(animationSpec = tween(600)) with fadeOut(animationSpec = tween(600))
        },
        label = "Theme Transition"
    ) { isDark ->
        val backgroundColor = if (isDark) Color(0xFF121212) else Color(0xFFF5F5F5)
        val textColor = if (isDark) Color.White else Color.Black

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor),
            color = backgroundColor
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier
                        .size(boxSize)
                        .background(boxColor)
                        .clickable { expanded = !expanded },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (expanded) "Grande" else "Pequeño",
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(40.dp))

                AnimatedVisibility(
                    visible = buttonVisible,
                    enter = slideInVertically(initialOffsetY = { 100 }) + fadeIn(),
                    exit = slideOutVertically(targetOffsetY = { 100 }) + fadeOut()
                ) {
                    Button(onClick = { buttonVisible = false }) {
                        Text("Desaparecer botón")
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))

                Button(onClick = { darkMode = !darkMode }) {
                    Text(
                        text = if (darkMode) "Cambiar a Modo Claro" else "Cambiar a Modo Oscuro",
                        color = textColor
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CombinedAnimationsExamplePreview() {
    CombinedAnimationsExample()
}
