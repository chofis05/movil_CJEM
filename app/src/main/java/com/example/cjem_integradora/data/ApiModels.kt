package com.example.cjem_integradora.data

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val success: Boolean,
    val usuario: Usuario?
)

data class Usuario(
    val id: Int,
    val nombre: String,
    val email: String,
    val puesto: String,
    val rol: String
)

data class UsuarioResponse(
    val id: Int,
    val nombre: String,
    val email: String,
    val puesto: String,
    val rol: String
)

data class UsuarioRegistro(
    val nombre: String,
    val email: String,
    val password: String,
    val puesto: String,
    val rol: String
)