package com.example.inputpengguna

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.inputpengguna.ui.theme.FormDataDiri // <-- PENTING: Import FormDataDiri
import com.example.inputpengguna.ui.theme.InputPenggunaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            InputPenggunaTheme {
                // Ganti Scaffold/Greeting dengan Surface
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Panggil Composable form Anda di sini
                    FormDataDiri()
                }
            }
        }
    }
}