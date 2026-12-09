package com.example.mathapp2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mathapp2.util.EvalResult
import com.example.mathapp2.util.ExpressionEvaluator
import java.math.BigInteger
import kotlin.math.E
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

@Composable
fun ScientificCalculatorScreen(modifier: Modifier = Modifier) {
    var expression by remember { mutableStateOf("") }
    var topDisplayText by remember { mutableStateOf("") }
    var mainDisplayText by remember { mutableStateOf("0") }
    var isEvaluated by remember { mutableStateOf(false) }

    // Angle mode: DEG (Degrees) vs RAD (Radians)
    var isDegrees by remember { mutableStateOf(true) }

    // Scroll states for display
    val mainScrollState = rememberScrollState()
    val topScrollState = rememberScrollState()

    LaunchedEffect(mainDisplayText) {
        mainScrollState.scrollTo(mainScrollState.maxValue)
    }

    LaunchedEffect(topDisplayText) {
        topScrollState.scrollTo(topScrollState.maxValue)
    }

    // History dialog
    val history = remember { mutableStateListOf<CalculationHistoryItem>() }
    var showHistoryDialog by remember { mutableStateOf(false) }

    fun addHistoryItem(expr: String, res: String) {
        if (expr.isBlank() || res.startsWith("Error")) return
        history.add(0, CalculationHistoryItem(expression = expr, result = res))
        if (history.size > 50) {
            history.removeAt(history.size - 1)
        }
    }

    fun evaluateFullExpression(expr: String): String {
        val trimmed = expr.trim()
        if (trimmed.isEmpty()) return "0"
        return try {
            val res = ExpressionEvaluator.evaluate(trimmed, emptyMap())
            when (res) {
                is EvalResult.Success -> formatFullOrScientificNumber(res.resultValue)
                is EvalResult.DivisionByZero -> "Error (div entre 0)"
                is EvalResult.Error -> "Error"
            }
        } catch (_: Exception) {
            "Error"
        }
    }

    fun applyScientificFunction(func: String) {
        val targetVal = (expression.toDoubleOrNull()
            ?: mainDisplayText.toDoubleOrNull()
            ?: 0.0)

        val newResultVal: Double? = when (func) {
            "sin" -> {
                val rad = if (isDegrees) Math.toRadians(targetVal) else targetVal
                sin(rad)
            }
            "cos" -> {
                val rad = if (isDegrees) Math.toRadians(targetVal) else targetVal
                cos(rad)
            }
            "tan" -> {
                val rad = if (isDegrees) Math.toRadians(targetVal) else targetVal
                if (isDegrees && (abs(targetVal % 180) == 90.0)) null else tan(rad)
            }
            "ln" -> if (targetVal <= 0) null else ln(targetVal)
            "log" -> if (targetVal <= 0) null else log10(targetVal)
            "1/x" -> if (targetVal == 0.0) null else 1.0 / targetVal
            "x²" -> targetVal * targetVal
            "x³" -> targetVal * targetVal * targetVal
            "²√x" -> if (targetVal < 0.0) null else sqrt(targetVal)
            "n!" -> {
                if (targetVal < 0 || targetVal % 1.0 != 0.0 || targetVal > 100) null
                else calculateFactorialDouble(targetVal.toInt())
            }
            "abs" -> abs(targetVal)
            "+/-" -> -targetVal
            "%" -> targetVal / 100.0
            else -> targetVal
        }

        if (newResultVal == null) {
            topDisplayText = "$func($targetVal)"
            mainDisplayText = "Error"
            expression = ""
            isEvaluated = true
        } else {
            val formatted = formatFullOrScientificNumber(newResultVal)
            val stepLabel = "$func(${formatFullOrScientificNumber(targetVal)})"
            topDisplayText = stepLabel
            mainDisplayText = formatted
            expression = formatted
            isEvaluated = true
        }
    }

    fun onButtonClick(symbol: String) {
        when (symbol) {
            "DEG", "RAD" -> {
                isDegrees = !isDegrees
            }
            "C" -> {
                expression = ""
                topDisplayText = ""
                mainDisplayText = "0"
                isEvaluated = false
            }
            "CE" -> {
                expression = ""
                mainDisplayText = "0"
                isEvaluated = false
            }
            "DEL" -> {
                if (isEvaluated) {
                    expression = ""
                    topDisplayText = ""
                    mainDisplayText = "0"
                    isEvaluated = false
                } else if (expression.isNotEmpty()) {
                    expression = expression.dropLast(1)
                    mainDisplayText = if (expression.isEmpty()) "0" else expression
                }
            }
            "π" -> {
                val piStr = formatFullOrScientificNumber(PI)
                if (isEvaluated || expression.isEmpty()) {
                    expression = piStr
                } else {
                    expression += piStr
                }
                mainDisplayText = expression
                isEvaluated = false
            }
            "e" -> {
                val eStr = formatFullOrScientificNumber(E)
                if (isEvaluated || expression.isEmpty()) {
                    expression = eStr
                } else {
                    expression += eStr
                }
                mainDisplayText = expression
                isEvaluated = false
            }
            "sin", "cos", "tan", "ln", "log", "1/x", "x²", "x³", "²√x", "n!", "abs", "+/-" -> {
                applyScientificFunction(symbol)
            }
            "=" -> {
                if (expression.isNotEmpty()) {
                    val computedRes = evaluateFullExpression(expression)
                    topDisplayText = expression
                    mainDisplayText = computedRes
                    addHistoryItem(expression, computedRes)
                    expression = if (computedRes.startsWith("Error")) "" else computedRes
                    isEvaluated = true
                }
            }
            "+", "-", "×", "÷", "^", "%" -> {
                if (isEvaluated) {
                    expression = if (mainDisplayText.startsWith("Error")) "" else mainDisplayText
                    isEvaluated = false
                }
                if (expression.isNotEmpty()) {
                    val lastChar = expression.last()
                    if (lastChar in listOf('+', '-', '×', '÷', '^', '%')) {
                        expression = expression.dropLast(1) + symbol
                    } else {
                        expression += symbol
                    }
                } else if (symbol == "-") {
                    expression = "-"
                }
                mainDisplayText = expression
            }
            else -> { // Numbers 0-9, decimal point, parentheses
                if (isEvaluated) {
                    expression = symbol
                    isEvaluated = false
                } else {
                    expression += symbol
                }
                mainDisplayText = expression
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Display Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
            ),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Header Row: DEG/RAD Chip & History Button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .clickable { showHistoryDialog = true }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = "Ver historial",
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (history.isEmpty()) "📜 Historial" else "📜 Historial (${history.size})",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }

                    FilterChip(
                        selected = isDegrees,
                        onClick = { isDegrees = !isDegrees },
                        label = {
                            Text(
                                text = if (isDegrees) "DEG (Grados)" else "RAD (Radianes)",
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Display Area
                Column(
                    horizontalAlignment = Alignment.End,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    if (topDisplayText.isNotEmpty()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(topScrollState),
                            horizontalArrangement = Arrangement.End
                        ) {
                            Text(
                                text = topDisplayText,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                                maxLines = 1,
                                softWrap = false,
                                textAlign = TextAlign.End
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(mainScrollState),
                        horizontalArrangement = Arrangement.End
                    ) {
                        Text(
                            text = mainDisplayText,
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            softWrap = false,
                            textAlign = TextAlign.End
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Scientific Keypad Grid (5 Columns x 7 Rows)
        val scientificButtons = listOf(
            listOf("sin", "cos", "tan", "π", "e"),
            listOf("ln", "log", "^", "x²", "x³"),
            listOf("1/x", "²√x", "n!", "(", ")"),
            listOf("%", "CE", "C", "DEL", "÷"),
            listOf("7", "8", "9", "×", "abs"),
            listOf("4", "5", "6", "-", "+/-"),
            listOf("1", "2", "3", "+", "=")
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(5.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            scientificButtons.forEach { row ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    row.forEach { symbol ->
                        ScientificKeypadButton(
                            symbol = symbol,
                            onClick = {
                                if (symbol == "0" && expression == "0") return@ScientificKeypadButton
                                onButtonClick(symbol)
                            },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
            // Bottom 0 & Decimal Row
            Row(
                horizontalArrangement = Arrangement.spacedBy(5.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                ScientificKeypadButton(
                    symbol = "0",
                    onClick = { onButtonClick("0") },
                    modifier = Modifier.weight(3f)
                )
                ScientificKeypadButton(
                    symbol = ".",
                    onClick = { onButtonClick(".") },
                    modifier = Modifier.weight(2f)
                )
            }
        }
    }

    // Pop-up Dialog for Calculation History
    if (showHistoryDialog) {
        AlertDialog(
            onDismissRequest = { showHistoryDialog = false },
            title = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.History,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Historial Científico",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    if (history.isEmpty()) {
                        Text(
                            text = "Sin historial aún. Las operaciones científicas calculadas aparecerán aquí.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f),
                            modifier = Modifier.padding(vertical = 12.dp)
                        )
                    } else {
                        Text(
                            text = "Toca cualquier operación para cargarla (${history.size}/50):",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        HorizontalDivider()
                        Spacer(modifier = Modifier.height(8.dp))
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(260.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            items(history) { item ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
                                        .clickable {
                                            topDisplayText = item.expression
                                            mainDisplayText = item.result
                                            expression = item.result
                                            isEvaluated = true
                                            showHistoryDialog = false
                                        }
                                        .padding(horizontal = 12.dp, vertical = 8.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = item.expression,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "= ${item.result}",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showHistoryDialog = false }) {
                    Text("Cerrar", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                if (history.isNotEmpty()) {
                    TextButton(
                        onClick = { history.clear() }
                    ) {
                        Icon(
                            imageVector = Icons.Default.DeleteOutline,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.error,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Borrar historial", color = MaterialTheme.colorScheme.error)
                    }
                }
            },
            shape = RoundedCornerShape(20.dp)
        )
    }
}

@Composable
private fun ScientificKeypadButton(
    symbol: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isOperator = symbol in listOf("÷", "×", "-", "+")
    val isEquals = symbol == "="
    val isSciFunc = symbol in listOf("sin", "cos", "tan", "ln", "log", "1/x", "x²", "x³", "²√x", "n!", "abs", "π", "e", "^", "(", ")")

    when {
        isEquals -> {
            Button(
                onClick = onClick,
                modifier = modifier.height(46.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(
                    text = symbol,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        symbol == "DEL" -> {
            OutlinedButton(
                onClick = onClick,
                modifier = modifier.height(46.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Backspace,
                    contentDescription = "Borrar",
                    modifier = Modifier.size(18.dp)
                )
            }
        }
        else -> {
            OutlinedButton(
                onClick = onClick,
                modifier = modifier.height(46.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (isSciFunc || isOperator) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                    contentColor = if (isOperator) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text(
                    text = symbol,
                    fontSize = if (symbol.length >= 3) 11.sp else 15.sp,
                    fontWeight = if (isSciFunc || isOperator) FontWeight.Bold else FontWeight.SemiBold
                )
            }
        }
    }
}

private fun calculateFactorialDouble(n: Int): Double {
    var result = BigInteger.ONE
    for (i in 2..n) {
        result = result.multiply(BigInteger.valueOf(i.toLong()))
    }
    return result.toDouble()
}
