package com.example.studentapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.studentapp.data.AppDatabase
import com.example.studentapp.ui.MainScreen
import com.example.studentapp.ui.theme.StudentAppTheme
import com.example.studentapp.ui.theme.ThemeMode
import com.example.studentapp.viewmodel.StudentViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dao = AppDatabase
            .getDatabase(applicationContext)
            .siswaDao()

        val prefs = getSharedPreferences("settings", MODE_PRIVATE)

        setContent {
            var themeMode by remember {
                mutableStateOf(
                    ThemeMode.valueOf(
                        prefs.getString("theme_mode", ThemeMode.SYSTEM.name)
                            ?: ThemeMode.SYSTEM.name
                    )
                )
            }

            StudentAppTheme(themeMode = themeMode) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: StudentViewModel = viewModel(
                        factory = StudentViewModel.provideFactory(dao)
                    )
                    MainScreen(
                        viewModel = viewModel,
                        themeMode = themeMode,
                        onThemeChange = {
                            themeMode = it
                            prefs.edit().putString("theme_mode", it.name).apply()
                        }
                    )
                }
            }
        }
    }
}