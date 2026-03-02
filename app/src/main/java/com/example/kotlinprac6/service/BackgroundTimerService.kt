package com.example.kotlinprac6.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.example.kotlinprac6.constants.*
import kotlinx.coroutines.*

class BackgroundTimerService : Service() {

    private val serviceScope = CoroutineScope(Dispatchers.Default + SupervisorJob())

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val seconds = intent?.getIntExtra(EXTRA_SECONDS_DELAY, 0) ?: 0

        serviceScope.launch {
            try {
                delay((seconds * 1000).toLong())
                showCompletionNotification()
            } catch (e: Exception) {
                // Игнорируем отмену
            } finally {
                stopSelf()
            }
        }

        return START_NOT_STICKY
    }

    private fun showCompletionNotification() {
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Создаем канал
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                TIMER_CHANNEL_ID,
                "Таймер завершен",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Уведомления о завершении таймера"
            }
            manager.createNotificationChannel(channel)
        }

        // Создаем уведомление
        val notification = NotificationCompat.Builder(this, TIMER_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("⏰ Таймер завершен!")
            .setContentText("Время вышло!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .setDefaults(NotificationCompat.DEFAULT_ALL)
            .build()

        manager.notify(NOTIFICATION_COMPLETION_ID, notification)
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        serviceScope.cancel()
        super.onDestroy()
    }
}