package com.example.segundoexamenproga3.data

import com.example.segundoexamenproga3.data.remote.ProductoDto
import com.example.segundoexamenproga3.data.remote.PublicacionDto
import com.example.segundoexamenproga3.data.remote.TipoCambioDto
import com.example.segundoexamenproga3.model.Producto
import com.example.segundoexamenproga3.model.Publicacion
import com.example.segundoexamenproga3.model.TipoCambio

// Conversiones DTO (forma de la API) -> modelo (lo que usa la app).
// Si una API cambia, solo se ajusta este archivo.

fun ProductoDto.aModelo(): Producto =
    Producto(
        id = id,
        titulo = title,
        descripcion = description,
        categoria = category,
        precio = price,
        imagenUrl = thumbnail
    )

fun TipoCambioDto.aModelo(): TipoCambio =
    TipoCambio(monedaBase = base, monedaCotizada = quote, tasa = rate, fecha = date)

fun PublicacionDto.aModelo(): Publicacion =
    Publicacion(id = id, usuarioId = userId, titulo = title, contenido = body)
