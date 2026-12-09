package com.example.mathapp2.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Functions
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.SquareFoot
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.ui.graphics.vector.ImageVector

enum class DrawerItem(
    val title: String,
    val description: String,
    val icon: ImageVector
) {
    CALCULATOR(
        title = "Calculadora Estándar",
        description = "Básica con historial",
        icon = Icons.Default.Calculate
    ),
    SCIENTIFIC(
        title = "Calculadora Científica",
        description = "Trigonometría, logaritmos y potencias",
        icon = Icons.Default.Functions
    ),
    UNIT_CONVERTER(
        title = "Convertidor de Unidades",
        description = "Longitud, peso y temperatura",
        icon = Icons.Default.Straighten
    ),
    GEOMETRY(
        title = "Geometría",
        description = "Área y perímetro de figuras",
        icon = Icons.Default.SquareFoot
    ),
    ABOUT(
        title = "Acerca de Suma",
        description = "Información y futuras extensiones",
        icon = Icons.Default.Info
    )
}
