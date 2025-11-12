package com.example.animatedvisibility

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.with
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

enum class UiState {
    Loading,
    Content,
    Error
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AnimatedContentExample() {
    var currentState by remember { mutableStateOf(UiState.Loading) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(onClick = {
            currentState = when (currentState) {
                UiState.Loading -> UiState.Content
                UiState.Content -> UiState.Error
                UiState.Error -> UiState.Loading
            }
        }) {
            Text("Cambiar estado")
        }

        Spacer(modifier = Modifier.height(32.dp))

        AnimatedContent(
            targetState = currentState,
            transitionSpec = {
                fadeIn(animationSpec = tween(500)) with fadeOut(animationSpec = tween(500))
            }
        ) { state ->
            when (state) {
                UiState.Loading -> Text("Cargando...")
                UiState.Content -> Text("Exitooo")
                UiState.Error -> Text("Errorrr")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AnimatedContentExamplePreview() {
    AnimatedContentExample()
}
