package com.atom.myapp.model

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

data class RegistroSalud(
    val id: String = UUID.randomUUID().toString(),
    val presion: Double,
    val oxigeno: Double,
    val azucar: Double,
    val fecha: String = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
)
