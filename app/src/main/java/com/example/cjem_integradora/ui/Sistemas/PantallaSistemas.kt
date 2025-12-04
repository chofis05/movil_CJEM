package com.example.cjem_integradora.ui.Sistemas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cjem_integradora.data.Usuario

@Composable
fun PantallaSistemas(
viewModel: UsuariosViewModel,
onAgregarUsuario: () -> Unit,
onVerUsuario: (Usuario) -> Unit,
onCerrarSesion: () -> Unit
) {
    val usuarios by viewModel.usuarios.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarUsuarios()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp)
    ) {
        // Encabezado
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Sistemas",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF7F44AD)
            )
            Button(
                onClick = onCerrarSesion,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7F44AD))
            ) {
                Text("Cerrar sesión", color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botón agregar usuario
        Button(
            onClick = onAgregarUsuario,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7F44AD))
        ) {
            Text("Agregar usuario", color = Color.White)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Título tabla
        Text("Usuarios registrados", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(12.dp))

        error?.let {
            Text(text = it, color = Color.Red, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Encabezado de tabla
        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
            Text("Nombre", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("Email", modifier = Modifier.weight(2f), fontWeight = FontWeight.Bold)
            Text("Puesto", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("Rol", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(60.dp)) // espacio para botón "Ver"
        }

        Divider()

        // 🔄 Lista con scroll
        LazyColumn {
            items(usuarios) { usuario ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(usuario.nombre, modifier = Modifier.weight(1f))
                    Text(usuario.email, modifier = Modifier.weight(2f))
                    Text(usuario.puesto, modifier = Modifier.weight(1f))
                    Text(usuario.rol, modifier = Modifier.weight(1f))
                    Button(
                        onClick = { onVerUsuario(usuario) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7F44AD)),
                        modifier = Modifier.width(60.dp)
                    ) {
                        Text("Ver", color = Color.White, fontSize = 12.sp)
                    }
                }
                Divider()
            }
        }
    }
}
