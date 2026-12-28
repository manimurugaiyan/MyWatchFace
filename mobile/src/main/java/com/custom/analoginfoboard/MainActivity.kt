package com.custom.analoginfoboard

import android.app.WallpaperManager
import android.content.ComponentName
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.concurrent.futures.await
import androidx.wear.remote.interactions.RemoteActivityHelper
import com.google.android.gms.wearable.Wearable
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CompanionScreen()
                }
            }
        }
    }

    @Composable
    private fun CompanionScreen() {
        val scope = rememberCoroutineScope()
        var statusText by remember { mutableStateOf("Ready to connect to Galaxy Watch") }
        var isSending by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Analog Info Board",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Live Daily Dashboard (8 configurable slots) + Burn-in Protected Analog AOD",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(28.dp))

            Button(
                enabled = !isSending,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                onClick = {
                    scope.launch {
                        isSending = true
                        statusText = "Checking connected watch..."
                        try {
                            val nodes = Wearable.getNodeClient(this@MainActivity).connectedNodes.await()
                            if (nodes.isEmpty()) {
                                statusText = "No connected Wear OS watch found. Ensure Bluetooth/Wi-Fi sync is active."
                            } else {
                                val targetNode = nodes.first()
                                val remoteHelper = RemoteActivityHelper(this@MainActivity)
                                val watchIntent = Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER).apply {
                                    addCategory(Intent.CATEGORY_DEFAULT)
                                    putExtra(
                                        WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,
                                        ComponentName(
                                            "com.custom.analoginfoboard",
                                            "androidx.wear.watchface.WatchFaceService"
                                        )
                                    )
                                }
                                remoteHelper.startRemoteActivity(watchIntent, targetNode.id).await()
                                statusText = "Sent apply request to ${targetNode.displayName}. Confirm on your watch or customize in Galaxy Wearable."
                            }
                        } catch (e: Exception) {
                            statusText = "Fallback: Opening Galaxy Wearable app..."
                            openGalaxyWearable()
                        } finally {
                            isSending = false
                        }
                    }
                }
            ) {
                Text("Apply Watch Face on Watch")
            }

            Spacer(modifier = Modifier.height(14.dp))

            OutlinedButton(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                onClick = { openGalaxyWearable() }
            ) {
                Text("Open Galaxy Wearable to Customize")
            }

            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = statusText,
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    private fun openGalaxyWearable() {
        val launchIntent = packageManager.getLaunchIntentForPackage("com.samsung.android.app.watchmanager")
        if (launchIntent != null) {
            startActivity(launchIntent)
        } else {
            Toast.makeText(this, "Galaxy Wearable app not found", Toast.LENGTH_SHORT).show()
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=com.samsung.android.app.watchmanager")
                )
            )
        }
    }
}
