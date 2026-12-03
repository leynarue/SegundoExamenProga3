package com.example.segundoexamenproga3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.segundoexamenproga3.ui.theme.SegundoExamenTheme

// Checkpoint 1: solo el punto de entrada. Las pantallas se agregan en el Checkpoint 2.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SegundoExamenTheme {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Explorador de productos y mercado")
                }
            }
        }
    }
}
