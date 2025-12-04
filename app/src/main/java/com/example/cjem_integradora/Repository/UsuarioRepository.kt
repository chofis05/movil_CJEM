package com.example.inisiosesion.repository

import com.example.cjem_integradora.network.RetrofitInstance
import com.example.cjem_integradora.data.LoginRequest
import com.example.cjem_integradora.data.LoginResponse
import com.example.cjem_integradora.data.Usuario
import com.example.cjem_integradora.data.UsuarioRegistro
import com.example.cjem_integradora.data.UsuarioResponse
import com.example.cjem_integradora.network.RetrofitClient
import retrofit2.Response

class UsuarioRepository {
    suspend fun login(email: String, password: String): Response<LoginResponse> {
        return RetrofitClient.api.login(LoginRequest(email, password))
    }

    suspend fun obtenerUsuarios(): Response<List<Usuario>> {
        return RetrofitClient.api.getUsuarios()
    }

    suspend fun registrarUsuario(usuario: UsuarioRegistro): Response<UsuarioResponse> {
        return RetrofitInstance.api.registrarUsuario(usuario)
    }
}

