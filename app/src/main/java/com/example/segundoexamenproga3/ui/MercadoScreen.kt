package com.example.segundoexamenproga3.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import coil.compose.AsyncImage
import com.example.segundoexamenproga3.model.Producto
import com.example.segundoexamenproga3.model.TipoCambio

@Composable
fun MercadoScreen(viewModel: MercadoViewModel = viewModel()) {
    val estado by viewModel.uiState.collectAsState()
    val error = estado.error

    Column(Modifier.fillMaxSize()) {
        // Encabezado con el titulo y el boton para volver a descargar
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Productos y mercado", style = MaterialTheme.typography.titleLarge)
            Button(onClick = viewModel::actualizar, enabled = !estado.cargando) { Text("Actualizar") }
        }

        when {
            // Sin datos todavia: circulo de carga o error a pantalla completa
            estado.productos.isEmpty() && estado.cargando ->
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            estado.productos.isEmpty() && error != null ->
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    MensajeDeError(mensaje = error, onReintentar = viewModel::actualizar)
                }
            else -> LazyColumn(Modifier.fillMaxSize()) {
                // Con datos: si fallo una actualizacion, el error se muestra arriba de la lista
                if (error != null) {
                    item {
                        Text(
                            text = error,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                }
                item { TarjetaTiposCambio(estado.tiposCambio) }
                items(estado.productos, key = { it.id }) { producto ->
                    TarjetaProducto(producto, estado.tiposCambio)
                }
            }
        }
    }
}

// Muestra las cotizaciones de Frankfurter: 1 USD = x EUR / x BOB
@Composable
private fun TarjetaTiposCambio(tiposCambio: List<TipoCambio>) {
    Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("Tipos de cambio", fontWeight = FontWeight.Bold)
            if (tiposCambio.isEmpty()) {
                Text("Sin cotizaciones descargadas")
            }
            tiposCambio.forEach { tipo ->
                Text("1 ${tipo.monedaBase} = ${"%.4f".format(tipo.tasa)} ${tipo.monedaCotizada}  (${tipo.fecha})")
            }
        }
    }
}

// Un producto con su imagen y su precio en USD convertido a EUR y BOB
@Composable
private fun TarjetaProducto(producto: Producto, tiposCambio: List<TipoCambio>) {
    Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = producto.imagenUrl,
                contentDescription = producto.titulo,
                modifier = Modifier.size(64.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(producto.titulo, fontWeight = FontWeight.Bold)
                Text(producto.categoria, style = MaterialTheme.typography.bodySmall)
                // Ejemplo: USD 9.99 · EUR 9.19 · BOB 119.40
                val precios = listOf("USD ${"%.2f".format(producto.precio)}") +
                    tiposCambio.map { "${it.monedaCotizada} ${"%.2f".format(it.convertir(producto.precio))}" }
                Text(precios.joinToString("  ·  "), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
