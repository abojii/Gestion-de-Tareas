package com.example.practica

import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.junit.Test


    class TareaManagerTest {

        @Test
        fun agregarTarea_incrementaListaEnUno() {
            val manager = TareaManager()

            manager.agregarTarea("Estudiar POO")

            assertEquals(1, manager.obtenerTareas().size)
        }

        @Test
        fun eliminarTarea_desapareceDeLaLista() {
            val manager = TareaManager()

            manager.agregarTarea("Tarea a eliminar")

            val id = manager.obtenerTareas()[0].id

            manager.eliminarTarea(id)

            assertTrue(manager.obtenerTareas().isEmpty())
        }

        @Test
        fun completarTarea_cambiaEstadoACompletada() {
            val manager = TareaManager()

            manager.agregarTarea("Hacer práctica")

            val id = manager.obtenerTareas()[0].id

            manager.completarTarea(id)

            assertTrue(manager.obtenerTareas()[0].completada)
        }

        @Test
        fun contarPendientes_retornaValorCorrecto() {
            val manager = TareaManager()

            manager.agregarTarea("Tarea 1")
            manager.agregarTarea("Tarea 2")

            val id = manager.obtenerTareas()[0].id

            manager.completarTarea(id)

            assertEquals(1, manager.contarPendientes())
        }

        @Test
        fun listaVacia_retornaCeroPendientes() {
            val manager = TareaManager()

            assertEquals(0, manager.contarPendientes())

        }

        @Test
        fun agregarTareaVacia_fallaLaPrueba() {
            val manager = TareaManager()

            manager.agregarTarea("")

            assertEquals(1, manager.obtenerTareas().size)
        }
    }