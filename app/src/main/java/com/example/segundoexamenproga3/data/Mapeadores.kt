package com.example.segundoexamenproga3.data

import com.example.segundoexamenproga3.data.local.ProductoEntity
import com.example.segundoexamenproga3.data.local.PublicacionEntity
import com.example.segundoexamenproga3.data.local.TipoCambioEntity
import com.example.segundoexamenproga3.data.remote.ProductoDto
import com.example.segundoexamenproga3.data.remote.PublicacionDto
import com.example.segundoexamenproga3.data.remote.TipoCambioDto
import com.example.segundoexamenproga3.model.Producto
import com.example.segundoexamenproga3.model.Publicacion
import com.example.segundoexamenproga3.model.TipoCambio

// Conversiones entre las tres formas de un dato:
//   DTO (forma de la API) -> modelo (lo que usa la app) <-> entidad (fila de Room).
// Si la API o la base de datos cambian, solo se ajusta este archivo.

// ---- DTO -> modelo ----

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

// ---- modelo -> entidad (para guardar en Room) ----

fun Producto.aEntidad(): ProductoEntity =
    ProductoEntity(
        id = id,
        titulo = titulo,
        descripcion = descripcion,
        categoria = categoria,
        precio = precio,
        imagenUrl = imagenUrl
    )

fun TipoCambio.aEntidad(): TipoCambioEntity =
    TipoCambioEntity(monedaBase = monedaBase, monedaCotizada = monedaCotizada, tasa = tasa, fecha = fecha)

fun Publicacion.aEntidad(): PublicacionEntity =
    PublicacionEntity(id = id, usuarioId = usuarioId, titulo = titulo, contenido = contenido)

// ---- entidad -> modelo (para mostrar lo guardado) ----

fun ProductoEntity.aModelo(): Producto =
    Producto(
        id = id,
        titulo = titulo,
        descripcion = descripcion,
        categoria = categoria,
        precio = precio,
        imagenUrl = imagenUrl
    )

fun TipoCambioEntity.aModelo(): TipoCambio =
    TipoCambio(monedaBase = monedaBase, monedaCotizada = monedaCotizada, tasa = tasa, fecha = fecha)

fun PublicacionEntity.aModelo(): Publicacion =
    Publicacion(id = id, usuarioId = usuarioId, titulo = titulo, contenido = contenido)
