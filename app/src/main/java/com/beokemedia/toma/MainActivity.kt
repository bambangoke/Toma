package com.beokemedia.toma

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.beokemedia.toma.ui.theme.TomaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TomaTheme(dynamicColor = false) {
                val viewModel: TimerViewModel = viewModel()
                TimerScreen(viewModel = viewModel)
            }
        }
    }
}
