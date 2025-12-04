package com.example.cjem_integradora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cjem_integradora.ui.InicioSesion.LoginScreen
import com.example.cjem_integradora.ui.Sistemas.PantallaSistemas
import com.example.cjem_integradora.ui.Sistemas.RegistroUsuarioScreen
import com.example.cjem_integradora.ui.Sistemas.UsuariosViewModel
import com.example.cjem_integradora.ui.theme.CJEMIntegradoraTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CJEMIntegradoraTheme {
                val navController = rememberNavController()

                NavHost(navController, startDestination = "login") {
                    composable("login") {
                        LoginScreen(
                            onLoginSuccess = { navController.navigate("sistemas") }
                        )
                    }
                    composable("sistemas") {
                        val usuariosViewModel: UsuariosViewModel = viewModel()
                        PantallaSistemas (
                            viewModel = usuariosViewModel,
                            onAgregarUsuario = { navController.navigate("registro") },
                            onVerUsuario = { usuario -> navController.navigate("detalle/${usuario.id}") },
                            onCerrarSesion = { navController.navigate("login") {
                                popUpTo("sistemas") { inclusive = true }
                            } }
                        )
                    }
                    composable("registro") {
                        RegistroUsuarioScreen(
                            onVolver = { navController.popBackStack() }
                        )
                    }
                }

            }
        }
    }
}

