package com.example.faceid

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat
import androidx.privacysandbox.tools.core.model.Type
import com.example.faceid.ui.navigation.Navigation
import com.example.faceid.ui.screens.HomeScreen
import com.example.faceid.ui.screens.ScanningScreen
import com.example.faceid.ui.theme.FaceIdTheme


class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.R)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
//        window.navigationBarColor = Color.Red.toArgb() // Transparent navigation bar
//        window.statusBarColor = Color.Transparent.toArgb() // Transparent status bar
//        window.decorView.setOnApplyWindowInsetsListener { view, insets ->
//            val statusBarInsets = insets.getInsets(android.view.WindowInsets.Type.statusBars())
//            view.setBackgroundColor(Color.Red.toArgb())
//            view.setPadding(0, statusBarInsets.top, 0, 0)
//            insets
//        }



        setContent {
            FaceIdTheme {
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                    HomeScreen()
//                    ScanningScreen()
                Navigation()

            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FaceIdTheme {
//        Greeting("Android")
        Navigation()
    }
}