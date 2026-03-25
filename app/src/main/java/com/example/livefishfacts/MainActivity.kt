// Marshal wahl

package com.example.livefishfacts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.livefishfacts.ui.theme.LiveFishFactsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LiveFishFactsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                ) {
                    FishFactsApp()
                }
            }
        }
    }
}
