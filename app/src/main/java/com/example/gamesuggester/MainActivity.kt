package com.example.gamesuggester

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.gamesuggester.ui.App
import com.example.gamesuggester.ui.NavVm
import com.example.gamesuggester.ui.theme.GameSuggesterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: NavVm = viewModel()

            GameSuggesterTheme(
                darkTheme = vm.darkTheme,   // 👈 controlled by VM
                dynamicColor = false
            ) {
                App(vm)
            }
        }
    }
}
