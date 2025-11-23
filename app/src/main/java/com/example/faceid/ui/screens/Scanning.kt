package com.example.faceid.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import coil.compose.rememberAsyncImagePainter
import androidx.navigation.NavController
import androidx.compose.ui.unit.dp

@Composable
fun ScanningScreen(navController: NavController, imageUri: String?) {
    var scanProgress by remember { mutableStateOf(0f) }

    val animatedAlpha by animateFloatAsState(
        targetValue = scanProgress,
        animationSpec = tween(
            durationMillis = 3000,
            easing = LinearEasing
        )
    )

    LaunchedEffect(Unit) {
        scanProgress = 1f
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF3892CF),  // plus clair
                        Color(0xFF143A6B), // intermédiaire
                        Color(0xFF0B2547), // très foncé
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = rememberAsyncImagePainter(model = imageUri),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp)
                        .graphicsLayer {
                            alpha = animatedAlpha
                        }
                        .background(Color.Blue.copy(alpha = 0.3f))
                )
            }

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}
