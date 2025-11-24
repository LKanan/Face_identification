package com.example.faceid.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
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
    Scaffold { innerPadding ->
        Column(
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
                .padding(innerPadding),
//            horizontalAlignment = Alignment.CenterHorizontally,
//            verticalArrangement = Arrangement.Center
        ) {


            // Photo frame area inspired by the provided mockup
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1F),
//                    contentAlignment = Alignment.Center
            )
            {
                Box(
                    Modifier
                        .fillMaxSize()
                        .padding(30.dp)
//                        .aspectRatio(3f / 4f)
                ) {
//                    // User image
                    Image(
                        painter = rememberAsyncImagePainter(model = imageUri),
                        contentDescription = null,
                        modifier = Modifier
                            .matchParentSize()
                            .clip(androidx.compose.foundation.shape.RoundedCornerShape(16.dp))
                            .padding(8.dp),
                        contentScale = ContentScale.Crop
                    )
//
//                    // Subtle dark overlay for better contrast
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(Color(0xFF0B2547).copy(alpha = 0.15f))
                    )
//
//                    // Animated scanning band
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .graphicsLayer { alpha = animatedAlpha }
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0x6638BDF8), // soft cyan-blue
                                        Color(0x3386E3FF),
                                        Color.Transparent
                                    )
                                )
                            )
                    )
//
//                    // Corner brackets overlay
                    Canvas(modifier = Modifier.matchParentSize()) {
                        val stroke = 6.dp.toPx()
                        val corner = 34.dp.toPx()
                        val color = Color(0xFF38BDF8) // cyan like the mockup

                        // top-left
                        drawLine(
                            color,
                            Offset(0f, 0f),
                            Offset(corner, 0f),
                            strokeWidth = stroke,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color,
                            Offset(0f, 0f),
                            Offset(0f, corner),
                            strokeWidth = stroke,
                            cap = StrokeCap.Round
                        )
                        // top-right
                        val w = size.width
                        drawLine(
                            color,
                            Offset(w, 0f),
                            Offset(w - corner, 0f),
                            strokeWidth = stroke,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color,
                            Offset(w, 0f),
                            Offset(w, corner),
                            strokeWidth = stroke,
                            cap = StrokeCap.Round
                        )
                        // bottom-left
                        val h = size.height
                        drawLine(
                            color,
                            Offset(0f, h),
                            Offset(corner, h),
                            strokeWidth = stroke,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color,
                            Offset(0f, h),
                            Offset(0f, h - corner),
                            strokeWidth = stroke,
                            cap = StrokeCap.Round
                        )
                        // bottom-right
                        drawLine(
                            color,
                            Offset(w, h),
                            Offset(w - corner, h),
                            strokeWidth = stroke,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color,
                            Offset(w, h),
                            Offset(w, h - corner),
                            strokeWidth = stroke,
                            cap = StrokeCap.Round
                        )
                    }
                }
            }
            Column(
                modifier = Modifier.weight(1F)
            ) {
            }


        }

    }

}