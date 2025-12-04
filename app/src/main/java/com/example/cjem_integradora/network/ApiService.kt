package com.example.inisiosesion.network

import com.example.cjem_integradora.data.LoginRequest
import com.example.cjem_integradora.data.LoginResponse
import com.example.cjem_integradora.data.Usuario
import com.example.cjem_integradora.data.UsuarioRegistro
import com.example.cjem_integradora.data.UsuarioResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("usuarios")
    suspend fun getUsuarios(): Response<List<Usuario>>

    @POST("usuarios")
    suspend fun registrarUsuario(@Body usuario: UsuarioRegistro): Response<UsuarioResponse>
}

