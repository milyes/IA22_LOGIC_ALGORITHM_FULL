package com.example.ia22

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.ia22.ui.screens.MainScreen
import com.example.ia22.ui.theme.IA22Theme
import com.example.ia22.viewmodel.AiViewModel

class MainActivity : ComponentActivity() {
    private val aiViewModel: AiViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            IA22Theme {
                MainScreen(viewModel = aiViewModel)
            }
        }
    }
}
