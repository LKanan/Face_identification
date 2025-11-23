package com.example.faceid.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.provider.Settings
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import com.example.faceid.R

@Composable
fun HomeScreen(navController: NavController) {
    // état pour stocker l'image choisie
    val context = LocalContext.current
    val selectedImageUri = remember { mutableStateOf<Uri?>(null) }

    // permission à demander en fonction de la version Android
    val readImagePermission = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        Manifest.permission.READ_MEDIA_IMAGES
    } else {
        Manifest.permission.READ_EXTERNAL_STORAGE
    }

    // Launcher pour sélectionner une image (GetContent)
    val pickImageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            selectedImageUri.value = uri
            // Ici tu peux faire autre chose avec l'uri (par ex. l'envoyer au ViewModel)
        }
    }

    // Launcher pour demander la permission
    val requestPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            // permission accordée, lancer le sélecteur
            pickImageLauncher.launch("image/*")
        } else {
            // permission refusée : on vérifie si l'utilisateur a coché "Ne plus demander"
            val activity = context as? android.app.Activity
            val shouldShowRationale = activity?.let {
                ActivityCompat.shouldShowRequestPermissionRationale(it, readImagePermission)
            } ?: false

            if (!shouldShowRationale) {
                // refus définitif -> on ouvre les paramètres de l'application
                Toast.makeText(context, "Permission refusée définitivement. Ouvrez les paramètres pour autoriser l'accès.", Toast.LENGTH_LONG).show()
                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.fromParts("package", context.packageName, null)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(intent)
            } else {
                Toast.makeText(context, "Permission refusée", Toast.LENGTH_SHORT).show()
            }
        }
    }

    Scaffold() { innerPadding ->    // Fond en dégradé vertical bleu foncé -> bleu moyen -> bleu plus clair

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
                .padding(innerPadding)
        ) {

            Image(
                painter = painterResource(R.drawable.face_illustration),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1F)
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1F),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = "FACE",
                        fontSize = MaterialTheme.typography.headlineLarge.fontSize,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFFFFFFF)
                    )
                    Spacer(modifier = Modifier.padding(1.dp))
                    Text(
                        text = "ID",
                        fontSize = MaterialTheme.typography.headlineLarge.fontSize,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF52A6E3)
                    )
                }
                Text(
                    modifier = Modifier
                        .padding(horizontal = 30.dp, vertical = 0.dp),
                    text = " Fournissez une photo et l'application l'analysera à l'aide d'un modèle de classification d'images entraîné pour identifier la correspondance la plus probable.",
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFFFFFF)
                )
                Spacer(modifier = Modifier.weight(1F))
                Button(
                    onClick = {
                        // Vérifier si la permission est déjà accordée
                        val hasPermission = ContextCompat.checkSelfPermission(
                            context,
                            readImagePermission
                        ) == PackageManager.PERMISSION_GRANTED

                        if (hasPermission) {
                            // lancer le sélecteur d'images
                            pickImageLauncher.launch("image/*")
                        } else {
                            // demander la permission
                            requestPermissionLauncher.launch(readImagePermission)
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color(0xFFFFFFFF)
                    ),
                    modifier = Modifier
                        .padding(horizontal = 0.dp, vertical = 60.dp)
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFF0B2547), // très foncé
                                    Color(0xFF3892CF),  // plus clair
                                )
                            )
                        ),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .padding(5.dp)
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.upload),
                            modifier = Modifier
                                .size(20.dp),
                            contentDescription = null,
                        )
                        Spacer(modifier = Modifier.padding(5.dp))
                        Text(
                            text = "SELECTIONNEZ UNE IMAGE",
                            fontWeight = FontWeight.Bold,
                            fontSize = MaterialTheme.typography.titleMedium.fontSize
                        )
                    }
                }
            }
        }

    }

    // Navigation vers ScanningScreen avec l'URI de l'image sélectionnée
    if (selectedImageUri.value != null) {
        val encodedUri = Uri.encode(selectedImageUri.value.toString())
        navController.navigate("scanning/$encodedUri")
    }
}
