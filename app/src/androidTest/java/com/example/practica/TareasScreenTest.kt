package com.example.practica

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.practica.ui.theme.TareasScreen
import org.junit.Rule
import org.junit.Test
class TareasScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun agregarTarea_muestraLaTareaEnPantalla() {

        composeTestRule.setContent {
            TareasScreen()
        }

        composeTestRule.onNodeWithText("Título")
            .performTextInput("Estudiar POO")

        composeTestRule.onNodeWithText("Agregar")
            .performClick()

        composeTestRule.onNodeWithText("Estudiar POO")
            .assertExists()
    }

    @Test
    fun botonAgregar_respondeAlClick() {

        composeTestRule.setContent {
            TareasScreen()
        }

        composeTestRule.onNodeWithText("Agregar")
            .assertExists()
            .performClick()
    }

    @Test
    fun campoEntrada_aceptaTexto() {

        composeTestRule.setContent {
            TareasScreen()
        }

        composeTestRule.onNodeWithText("Título")
            .performTextInput("Matemáticas")

        composeTestRule.onNodeWithText("Matemáticas")
            .assertExists()
    }

    @Test
    fun eliminarTarea_desapareceDeLaPantalla() {
        composeTestRule.setContent {
            TareasScreen()
        }

        composeTestRule.onNodeWithText("Título")
            .performTextInput("Tarea para eliminar")

        composeTestRule.onNodeWithText("Agregar")
            .performClick()

        composeTestRule.onNodeWithText("Eliminar")
            .performClick()

        composeTestRule.onNodeWithText("Tarea para eliminar")
            .assertDoesNotExist()
    }

    @Test
    fun mostrarPendientes_muestraCantidadCorrecta() {
        composeTestRule.setContent {
            TareasScreen()
        }

        composeTestRule.onNodeWithText("Título")
            .performTextInput("Tarea pendiente")

        composeTestRule.onNodeWithText("Agregar")
            .performClick()

        composeTestRule.onNodeWithText("Pendientes: 1")
            .assertExists()
    }

}