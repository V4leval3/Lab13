package com.example.animatedvisibility

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun AnimateSizeAndPositionExample() {
    var moved by remember { mutableStateOf(false) }

    val size by animateDpAsState(
        targetValue = if (moved) 150.dp else 80.dp,
        animationSpec = tween(durationMillis = 600)
    )

    val offsetX by animateDpAsState(
        targetValue = if (moved) 120.dp else 0.dp,
        animationSpec = tween(durationMillis = 600)
    )

    val offsetY by animateDpAsState(
        targetValue = if (moved) 200.dp else 0.dp,
        animationSpec = tween(durationMillis = 600)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(onClick = { moved = !moved }) {
            Text(if (moved) "Volver" else "Mover cuadro")
        }

        Spacer(modifier = Modifier.height(40.dp))

        Box(
            modifier = Modifier
                .offset(x = offsetX, y = offsetY)
                .size(size)
                .background(Color.Magenta)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AnimateSizeAndPositionExamplePreview() {
    AnimateSizeAndPositionExample()
}
