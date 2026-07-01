package com.example.practica.ui.theme


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.practica.Tarea

@Composable
fun TareasScreen() {
    var titulo by remember { mutableStateOf("") }
    val tareas = remember { mutableStateListOf<Tarea>() }
    var siguienteId by remember { mutableStateOf(1) }
    var filtro by remember { mutableStateOf("Todas") }

    val tareasFiltradas = when (filtro) {
        "Pendientes" -> tareas.filter { !it.completada }
        "Completadas" -> tareas.filter { it.completada }
        "A-Z" -> tareas.sortedBy { it.titulo.lowercase() }
        else -> tareas
    }

    val porcentaje = if (tareas.isEmpty()) {
        0
    } else {
        (tareas.count { it.completada } * 100) / tareas.size
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        OutlinedTextField(
            value = titulo,
            onValueChange = { titulo = it },
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (titulo.isNotBlank()) {
                    tareas.add(
                        Tarea(
                            id = siguienteId++,
                            titulo = titulo,
                            completada = false
                        )
                    )
                    titulo = ""
                }
            }
        ) {
            Text("Agregar")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text("Pendientes: ${tareas.count { !it.completada }}")
        Text("Completadas: $porcentaje%")

        Spacer(modifier = Modifier.height(12.dp))

        Row {
            Button(onClick = { filtro = "Todas" }) {
                Text("Todas")
            }

            Spacer(modifier = Modifier.width(6.dp))

            Button(onClick = { filtro = "Pendientes" }) {
                Text("Pendientes")
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            Button(onClick = { filtro = "Completadas" }) {
                Text("Completadas")
            }

            Spacer(modifier = Modifier.width(6.dp))

            Button(onClick = { filtro = "A-Z" }) {
                Text("A-Z")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(tareasFiltradas) { tarea ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(tarea.titulo)
                        Text(if (tarea.completada) "Completada" else "Pendiente")

                        Row {
                            Button(
                                onClick = {
                                    val index = tareas.indexOfFirst { it.id == tarea.id }
                                    if (index != -1) {
                                        tareas[index] = tarea.copy(completada = true)
                                    }
                                }
                            ) {
                                Text("Completar")
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Button(
                                onClick = {
                                    tareas.removeIf { it.id == tarea.id }
                                }
                            ) {
                                Text("Eliminar")
                            }
                        }
                    }
                }
            }
        }
    }
}