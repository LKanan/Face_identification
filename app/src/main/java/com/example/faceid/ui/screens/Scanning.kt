package com.example.faceid.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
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
import androidx.compose.ui.text.font.FontWeight
import coil.compose.rememberAsyncImagePainter
import androidx.navigation.NavController
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.sin

@OptIn(ExperimentalMaterial3Api::class)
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
    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            modifier = Modifier
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    navigationIconContentColor = Color.White,
                    titleContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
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
                        .padding(horizontal = 30.dp)
                )
                {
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
//                    // Animated scanning band + sparkles
                    run {
                        val infinite = rememberInfiniteTransition(label = "scan_infinite")
                        val scanFraction by infinite.animateFloat(
                            initialValue = 0.2f,
                            targetValue = 0.8f,
                            animationSpec = infiniteRepeatable(
                                animation = tween(durationMillis = 2200, easing = LinearEasing),
                                repeatMode = RepeatMode.Restart
                            ),
                            label = "scan_fraction"
                        )
                        val sparkleTick by infinite.animateFloat(
                            initialValue = 0f,
                            targetValue = (2f * PI).toFloat(),
                            animationSpec = infiniteRepeatable(
                                animation = tween(durationMillis = 1600, easing = LinearEasing),
                                repeatMode = RepeatMode.Restart
                            ),
                            label = "sparkle_tick"
                        )

                        data class Sparkle(
                            val nx: Float,
                            val ny: Float,
                            val radiusDp: Float,
                            val phase: Float,
                            val speed: Float
                        )

                        val sparkles = remember {
                            val r = kotlin.random.Random(1337)
                            List(42) {
                                Sparkle(
                                    nx = r.nextFloat(),
                                    ny = r.nextFloat(),
                                    radiusDp = 1.2f + r.nextFloat() * 2.2f,
                                    phase = r.nextFloat() * (2f * PI).toFloat(),
                                    speed = 0.6f + r.nextFloat() * 1.6f
                                )
                            }
                        }

                        Canvas(
                            modifier = Modifier
                                .matchParentSize()
                                .graphicsLayer { alpha = animatedAlpha }
                        ) {
                            val w = size.width
                            val h = size.height

                            val bandHeight = 120.dp.toPx()
                            val yTop = (h + bandHeight) * scanFraction - bandHeight

                            drawRect(
                                brush = Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0x22048ED0),
                                        Color(0x6602608C),
                                        Color(0x3311BDF2),
                                        Color.Transparent
                                    ),
                                    startY = yTop,
                                    endY = yTop + bandHeight
                                ),
                                topLeft = Offset(0f, yTop),
                                size = androidx.compose.ui.geometry.Size(w, bandHeight)
                            )

                            for (s in sparkles) {
                                val cx = s.nx * w
                                val cy = s.ny * h
                                val phase = sparkleTick * s.speed + s.phase
                                val a = ((sin(phase.toDouble()) + 1.0) / 2.0).toFloat()
                                val alpha = 0.15f + a * 0.85f
                                val radius = s.radiusDp.dp.toPx()

                                drawCircle(
                                    color = Color.White.copy(alpha = alpha),
                                    radius = radius,
                                    center = Offset(cx, cy)
                                )
                            }
                        }
                    }
//
//                    // Corner brackets overlay
                    Canvas(modifier = Modifier.matchParentSize()) {
                        val stroke = 6.dp.toPx()
                        val corner = 40.dp.toPx()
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
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1F),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text="40%",
                    color=Color(0xFF38BDF8),
                    fontSize = MaterialTheme.typography.headlineSmall.fontSize,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.padding(5.dp))
                LinearProgressIndicator(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(15.dp)
                        .padding(horizontal = 25.dp),
                    color = Color(0xFF38BDF8),
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                )
                Spacer(modifier = Modifier
                    .padding(15.dp))
                Text(
                    text = "SCANNING ...",
                    color = Color(0xFFFFFFFF),
                    fontSize = MaterialTheme.typography.headlineLarge.fontSize,
                    fontWeight = FontWeight.Bold
                )
            }


        }

    }

}




