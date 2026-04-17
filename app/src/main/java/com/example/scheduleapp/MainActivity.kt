package com.example.scheduleapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.scheduleapp.ui.CalendarScreen
import com.example.scheduleapp.ui.MainViewModel
import com.example.scheduleapp.ui.theme.ScheduleAppTheme
import com.example.scheduleapp.util.NotificationHelper

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize notification channels
        NotificationHelper.createNotificationChannel(this)
        
        setContent {
            ScheduleAppTheme {
                val viewModel: MainViewModel = viewModel()
                CalendarScreen(viewModel = viewModel)
            }
        }
    }
}
