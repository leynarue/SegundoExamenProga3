package com.example.segundoexamenproga3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PublicacionesScreen(viewModel: PublicacionesViewModel = viewModel()) {
    val estado by viewModel.uiState.collectAsState()
    val error = estado.error

    Column(Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Publicaciones", style = MaterialTheme.typography.titleLarge)
            Button(onClick = viewModel::actualizar, enabled = !estado.cargando) { Text("Actualizar") }
        }

        when {
            estado.publicaciones.isEmpty() && estado.cargando ->
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            estado.publicaciones.isEmpty() && error != null ->
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    MensajeDeError(mensaje = error, onReintentar = viewModel::actualizar)
                }
            else -> LazyColumn(Modifier.fillMaxSize()) {
                if (error != null) {
                    item {
                        Text(
                            text = error,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                }
                items(estado.publicaciones, key = { it.id }) { publicacion ->
                    Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)) {
                        Column(Modifier.padding(12.dp)) {
                            Text(publicacion.titulo, fontWeight = FontWeight.Bold)
                            Text(publicacion.contenido, style = MaterialTheme.typography.bodyMedium)
                            Text(
                                "Publicación #${publicacion.id} · Usuario ${publicacion.usuarioId}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}
