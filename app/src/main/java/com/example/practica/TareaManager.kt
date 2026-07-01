package com.example.practica

class TareaManager {
    private val tareas = mutableListOf<Tarea>()
    private var siguienteId = 1

    fun agregarTarea(titulo: String, descripcion: String = "") {
        if (titulo.isBlank()) return

        tareas.add(
            Tarea(
                id = siguienteId++,
                titulo = titulo,
                descripcion = descripcion,
                completada = false
            )
        )
    }

    fun eliminarTarea(id: Int) {
        tareas.removeIf { it.id == id }
    }

    fun completarTarea(id: Int) {
        val index = tareas.indexOfFirst { it.id == id }

        if (index != -1) {
            val tareaActual = tareas[index]
            tareas[index] = tareaActual.copy(completada = true)
        }
    }

    fun obtenerTareas(): List<Tarea> {
        return tareas
    }

    fun obtenerTareasPendientes(): List<Tarea> {
        return tareas.filter { !it.completada }
    }

    fun contarPendientes(): Int {
        return tareas.count { !it.completada }
    }
}