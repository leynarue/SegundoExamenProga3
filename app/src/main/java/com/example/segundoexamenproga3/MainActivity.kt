package com.example.segundoexamenproga3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.segundoexamenproga3.ui.MercadoScreen
import com.example.segundoexamenproga3.ui.PublicacionesScreen
import com.example.segundoexamenproga3.ui.theme.SegundoExamenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SegundoExamenTheme {
                // 0 = Mercado, 1 = Publicaciones. rememberSaveable lo conserva al girar la pantalla.
                var pestana by rememberSaveable { mutableIntStateOf(0) }

                Scaffold(
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = pestana == 0,
                                onClick = { pestana = 0 },
                                icon = { Text("🛒") },
                                label = { Text("Mercado") }
                            )
                            NavigationBarItem(
                                selected = pestana == 1,
                                onClick = { pestana = 1 },
                                icon = { Text("📝") },
                                label = { Text("Publicaciones") }
                            )
                        }
                    }
                ) { padding ->
                    Box(Modifier.padding(padding)) {
                        if (pestana == 0) MercadoScreen() else PublicacionesScreen()
                    }
                }
            }
        }
    }
}
