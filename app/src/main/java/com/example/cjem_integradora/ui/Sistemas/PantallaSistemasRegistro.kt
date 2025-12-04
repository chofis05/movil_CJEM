package com.example.cjem_integradora.ui.Sistemas

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cjem_integradora.data.UsuarioRegistro

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroUsuarioScreen(
    viewModel: SistemasRegistroViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    onVolver: () -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var puesto by remember { mutableStateOf("") }
    var departamento by remember { mutableStateOf("") }

    val context = LocalContext.current
    val mensaje = viewModel.mensaje

    LaunchedEffect(mensaje) {
        mensaje?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
            if (it.contains("Usuario registrado correctamente")) {
                onVolver()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF7F44AD))
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Sistemas – Registro de Usuarios",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Formulario de Registro",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF7F44AD)
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre del usuario") },
                    placeholder = { Text("Ej. Arturo Pérez") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    placeholder = { Text("Ej. usuario@cjem.mx") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    placeholder = { Text("********") },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(12.dp))

                var expandedPuesto by remember { mutableStateOf(false) }
                val puestos = listOf("coordinador", "administrador", "trabajador")

                ExposedDropdownMenuBox(
                    expanded = expandedPuesto,
                    onExpandedChange = { expandedPuesto = it }
                ) {
                    OutlinedTextField(
                        value = puesto,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Puesto") },
                        placeholder = { Text("Seleccione un puesto") },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedPuesto,
                        onDismissRequest = { expandedPuesto = false }
                    ) {
                        puestos.forEach {
                            DropdownMenuItem(
                                text = { Text(it) },
                                onClick = {
                                    puesto = it
                                    expandedPuesto = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                var expandedDepto by remember { mutableStateOf(false) }
                val departamentos = listOf(
                    "recepcion", "trabajo_social", "psicologia",
                    "medico", "sistemas", "ludoteca"
                )

                ExposedDropdownMenuBox(
                    expanded = expandedDepto,
                    onExpandedChange = { expandedDepto = it }
                ) {
                    OutlinedTextField(
                        value = departamento,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Departamento") },
                        placeholder = { Text("Seleccione un rol") },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedDepto,
                        onDismissRequest = { expandedDepto = false }
                    ) {
                        departamentos.forEach {
                            DropdownMenuItem(
                                text = { Text(it) },
                                onClick = {
                                    departamento = it
                                    expandedDepto = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = {
                            val usuario = UsuarioRegistro(
                                nombre, email, password, puesto, departamento
                            )
                            viewModel.registrarUsuario(usuario)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF7F44AD))
                    ) {
                        Text("Registrar", color = Color.White)
                    }

                    Button(
                        onClick = onVolver,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
                    ) {
                        Text("Volver", color = Color.White)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("© 2025 CJEM | Sistemas", fontSize = 12.sp, color = Color.Gray)
        }
    }
}
