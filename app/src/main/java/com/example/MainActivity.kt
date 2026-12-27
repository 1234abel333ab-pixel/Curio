package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.CurioDatabase
import com.example.data.CurioRepository
import com.example.data.UserPreferences
import com.example.ui.CurioApp
import com.example.ui.CurioViewModel
import com.example.ui.theme.CurioTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()

    val database = CurioDatabase.getInstance(applicationContext)
    val repository = CurioRepository(database.curioDao())
    val preferences = UserPreferences(applicationContext)

    setContent {
      val curioViewModel: CurioViewModel = viewModel(
        factory = CurioViewModel.factory(repository, preferences),
      )
      val uiState by curioViewModel.uiState.collectAsStateWithLifecycle()
      val isDarkMode = uiState.darkThemeOverride ?: isSystemInDarkTheme()

      CurioTheme(darkTheme = isDarkMode) {
        CurioApp(
          viewModel = curioViewModel,
          isDarkMode = isDarkMode,
        )
      }
    }
  }
}
