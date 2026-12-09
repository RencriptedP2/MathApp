package com.example.mathapp2.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs

enum class ShapeType(val displayName: String) {
    RECTANGLE("Rectángulo"),
    CIRCLE("Círculo"),
    TRIANGLE("Triángulo")
}

@Composable
fun GeometryScreen(modifier: Modifier = Modifier) {
    var selectedShape by remember { mutableStateOf(ShapeType.RECTANGLE) }

    var length by remember { mutableStateOf("5") }
    var width by remember { mutableStateOf("3") }

    var radius by remember { mutableStateOf("4") }

    var base by remember { mutableStateOf("6") }
    var height by remember { mutableStateOf("4") }
    var sideA by remember { mutableStateOf("5") }
    var sideB by remember { mutableStateOf("6") }
    var sideC by remember { mutableStateOf("5") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Selecciona Figura",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            ShapeType.entries.forEach { shape ->
                FilterChip(
                    selected = shape == selectedShape,
                    onClick = { selectedShape = shape },
                    label = { Text(shape.displayName) }
                )
            }
        }

        when (selectedShape) {
            ShapeType.RECTANGLE -> {
                OutlinedTextField(
                    value = length,
                    onValueChange = { length = it },
                    label = { Text("Longitud (l)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )
                OutlinedTextField(
                    value = width,
                    onValueChange = { width = it },
                    label = { Text("Ancho (w)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                val lVal = abs(length.toDoubleOrNull() ?: 0.0)
                val wVal = abs(width.toDoubleOrNull() ?: 0.0)
                val area = lVal * wVal
                val perimeter = 2 * (lVal + wVal)

                RectangleGraphicCard(length = lVal, width = wVal)

                GeometryResultCard(
                    formulaText = "Área = l × w  |  Perímetro = 2(l + w)",
                    areaText = formatNumber(area),
                    perimeterLabel = "Perímetro",
                    perimeterText = formatNumber(perimeter)
                )
            }
            ShapeType.CIRCLE -> {
                OutlinedTextField(
                    value = radius,
                    onValueChange = { radius = it },
                    label = { Text("Radio (r)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                )

                val rVal = abs(radius.toDoubleOrNull() ?: 0.0)
                val area = PI * rVal * rVal
                val circumference = 2 * PI * rVal

                CircleGraphicCard(radius = rVal)

                GeometryResultCard(
                    formulaText = "Área = πr²  |  Circunferencia = 2πr",
                    areaText = formatNumber(area),
                    perimeterLabel = "Circunferencia",
                    perimeterText = formatNumber(circumference)
                )
            }
            ShapeType.TRIANGLE -> {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = base,
                        onValueChange = {
                            base = it
                            sideB = it
                        },
                        label = { Text("Base (b)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = height,
                        onValueChange = { height = it },
                        label = { Text("Altura (h)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                Text(
                    text = "Longitud de lados (para calcular el perímetro)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = sideA,
                        onValueChange = { sideA = it },
                        label = { Text("Lado A") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = sideB,
                        onValueChange = { sideB = it },
                        label = { Text("Lado B") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = sideC,
                        onValueChange = { sideC = it },
                        label = { Text("Lado C") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        singleLine = true,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp)
                    )
                }

                val bVal = abs(base.toDoubleOrNull() ?: 0.0)
                val hVal = abs(height.toDoubleOrNull() ?: 0.0)
                val aVal = abs(sideA.toDoubleOrNull() ?: 0.0)
                val bSideVal = abs(sideB.toDoubleOrNull() ?: 0.0)
                val cVal = abs(sideC.toDoubleOrNull() ?: 0.0)

                val area = 0.5 * bVal * hVal
                val perimeter = aVal + bSideVal + cVal

                TriangleGraphicCard(
                    base = bVal,
                    height = hVal,
                    sideA = aVal,
                    sideC = cVal
                )

                GeometryResultCard(
                    formulaText = "Área = ½ × b × h  |  Perímetro = a + b + c",
                    areaText = formatNumber(area),
                    perimeterLabel = "Perímetro",
                    perimeterText = formatNumber(perimeter)
                )
            }
        }
    }
}

@Composable
private fun RectangleGraphicCard(length: Double, width: Double) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val fillColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
    val textColor = MaterialTheme.colorScheme.onSurface
    val textMeasurer = rememberTextMeasurer()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Gráfico del Rectángulo",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(12.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            ) {
                val canvasW = size.width
                val canvasH = size.height

                val rawRatio = if (length > 0) width / length else 1.0
                val ratio = rawRatio.coerceIn(0.3, 3.0)

                val maxW = canvasW * 0.60f
                val maxH = canvasH * 0.60f

                val (drawW, drawH) = if (ratio <= 1.0) {
                    val w = maxW
                    val h = (w * ratio).toFloat().coerceIn(30f, maxH)
                    Pair(w, h)
                } else {
                    val h = maxH
                    val w = (h / ratio).toFloat().coerceIn(30f, maxW)
                    Pair(w, h)
                }

                val left = (canvasW - drawW) / 2f
                val top = (canvasH - drawH) / 2f

                // Fill
                drawRoundRect(
                    color = fillColor,
                    topLeft = Offset(left, top),
                    size = Size(drawW, drawH),
                    cornerRadius = CornerRadius(10f, 10f)
                )

                // Outline
                drawRoundRect(
                    color = primaryColor,
                    topLeft = Offset(left, top),
                    size = Size(drawW, drawH),
                    cornerRadius = CornerRadius(10f, 10f),
                    style = Stroke(width = 4f)
                )

                // Top label (Length)
                val lengthText = "l = ${formatNumber(length)}"
                val lLayout = textMeasurer.measure(
                    text = lengthText,
                    style = TextStyle(color = textColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                )
                drawText(
                    textLayoutResult = lLayout,
                    topLeft = Offset((canvasW - lLayout.size.width) / 2f, top - lLayout.size.height - 4f)
                )

                // Right label (Width)
                val widthText = "w = ${formatNumber(width)}"
                val wLayout = textMeasurer.measure(
                    text = widthText,
                    style = TextStyle(color = textColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                )
                drawText(
                    textLayoutResult = wLayout,
                    topLeft = Offset(left + drawW + 8f, (canvasH - wLayout.size.height) / 2f)
                )
            }
        }
    }
}

@Composable
private fun CircleGraphicCard(radius: Double) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val fillColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
    val textColor = MaterialTheme.colorScheme.onSurface
    val textMeasurer = rememberTextMeasurer()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Gráfico del Círculo",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(12.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            ) {
                val canvasW = size.width
                val canvasH = size.height
                val center = Offset(canvasW / 2f, canvasH / 2f)
                val drawRadius = (minOf(canvasW, canvasH) * 0.35f).coerceAtLeast(40f)

                // Fill
                drawCircle(
                    color = fillColor,
                    radius = drawRadius,
                    center = center
                )

                // Outline
                drawCircle(
                    color = primaryColor,
                    radius = drawRadius,
                    center = center,
                    style = Stroke(width = 4f)
                )

                // Center Point
                drawCircle(
                    color = primaryColor,
                    radius = 6f,
                    center = center
                )

                // Radius Line from center to right edge
                val rightEdge = Offset(center.x + drawRadius, center.y)
                drawLine(
                    color = primaryColor,
                    start = center,
                    end = rightEdge,
                    strokeWidth = 3f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f), 0f)
                )

                // Radius text label
                val rText = "r = ${formatNumber(radius)}"
                val rLayout = textMeasurer.measure(
                    text = rText,
                    style = TextStyle(color = textColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                )
                drawText(
                    textLayoutResult = rLayout,
                    topLeft = Offset(center.x + (drawRadius - rLayout.size.width) / 2f, center.y - rLayout.size.height - 4f)
                )
            }
        }
    }
}

@Composable
private fun TriangleGraphicCard(
    base: Double,
    height: Double,
    sideA: Double,
    sideC: Double
) {
    val primaryColor = MaterialTheme.colorScheme.primary
    val fillColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
    val textColor = MaterialTheme.colorScheme.onSurface
    val textMeasurer = rememberTextMeasurer()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Gráfico del Triángulo",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(12.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
            ) {
                val canvasW = size.width
                val canvasH = size.height

                val drawW = (canvasW * 0.60f).coerceAtLeast(80f)
                val drawH = (canvasH * 0.60f).coerceAtLeast(60f)

                val p1 = Offset(canvasW / 2f, (canvasH - drawH) / 2f) // Apex
                val p2 = Offset((canvasW - drawW) / 2f, (canvasH + drawH) / 2f) // Bottom left
                val p3 = Offset((canvasW + drawW) / 2f, (canvasH + drawH) / 2f) // Bottom right

                val path = Path().apply {
                    moveTo(p1.x, p1.y)
                    lineTo(p2.x, p2.y)
                    lineTo(p3.x, p3.y)
                    close()
                }

                // Fill
                drawPath(path = path, color = fillColor)

                // Outline
                drawPath(path = path, color = primaryColor, style = Stroke(width = 4f))

                // Dashed Height Line
                val pBaseMiddle = Offset(canvasW / 2f, (canvasH + drawH) / 2f)
                drawLine(
                    color = primaryColor,
                    start = p1,
                    end = pBaseMiddle,
                    strokeWidth = 3f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f), 0f)
                )

                // Height Label h
                val hText = "h = ${formatNumber(height)}"
                val hLayout = textMeasurer.measure(
                    text = hText,
                    style = TextStyle(color = textColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                )
                drawText(
                    textLayoutResult = hLayout,
                    topLeft = Offset(p1.x + 6f, (p1.y + pBaseMiddle.y) / 2f - hLayout.size.height / 2f)
                )

                // Base / Side B Label
                val bText = "b = ${formatNumber(base)}"
                val bLayout = textMeasurer.measure(
                    text = bText,
                    style = TextStyle(color = textColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                )
                drawText(
                    textLayoutResult = bLayout,
                    topLeft = Offset((canvasW - bLayout.size.width) / 2f, p2.y + 4f)
                )

                // Side A Label (left side)
                val aText = "a = ${formatNumber(sideA)}"
                val aLayout = textMeasurer.measure(
                    text = aText,
                    style = TextStyle(color = textColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                )
                drawText(
                    textLayoutResult = aLayout,
                    topLeft = Offset((p1.x + p2.x) / 2f - aLayout.size.width - 6f, (p1.y + p2.y) / 2f - 10f)
                )

                // Side C Label (right side)
                val cText = "c = ${formatNumber(sideC)}"
                val cLayout = textMeasurer.measure(
                    text = cText,
                    style = TextStyle(color = textColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                )
                drawText(
                    textLayoutResult = cLayout,
                    topLeft = Offset((p1.x + p3.x) / 2f + 6f, (p1.y + p3.y) / 2f - 10f)
                )
            }
        }
    }
}

@Composable
private fun GeometryResultCard(
    formulaText: String,
    areaText: String,
    perimeterLabel: String,
    perimeterText: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Fórmulas: $formulaText",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Área calculada",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                    )
                    Text(
                        text = areaText,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Column {
                    Text(
                        text = perimeterLabel,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                    )
                    Text(
                        text = perimeterText,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}

private fun formatNumber(value: Double): String {
    return if (value % 1.0 == 0.0 && !value.isInfinite()) {
        value.toLong().toString()
    } else {
        String.format(Locale.US, "%.4f", value).trimEnd('0').trimEnd('.')
    }
}
