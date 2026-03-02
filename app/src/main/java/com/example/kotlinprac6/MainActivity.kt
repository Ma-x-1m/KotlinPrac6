package com.example.kotlinprac6

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlinprac6.service.BackgroundTimerService
import com.example.kotlinprac6.ui.timer.TimerInputScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { paddingValues ->
                    Surface(
                        modifier = Modifier.padding(paddingValues)
                    ) {
                        TimerInputScreen(
                            modifier = Modifier.padding(16.dp),
                            onStartTimer = { seconds ->
                                val intent = Intent(this, BackgroundTimerService::class.java).apply {
                                    putExtra(com.example.kotlinprac6.constants.EXTRA_SECONDS_DELAY, seconds)
                                }
                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                    startForegroundService(intent)
                                } else {
                                    startService(intent)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}