package com.example.mathapp2.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import java.text.DecimalFormat
import java.text.DecimalFormatSymbols
import java.util.Locale
import kotlin.math.abs
import kotlin.math.sqrt

data class CalculationHistoryItem(
    val expression: String,
    val result: String
)

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier) {
    var expression by remember { mutableStateOf("") }
    var topDisplayText by remember { mutableStateOf("") }
    var mainDisplayText by remember { mutableStateOf("0") }
    var isEvaluated by remember { mutableStateOf(false) }

    // Last operation state for repeated '=' (Enter) operations
    var lastOperator by remember { mutableStateOf<String?>(null) }
    var lastOperand by remember { mutableStateOf<String?>(null) }

    // Scroll states to automatically follow text as it's typed off-screen
    val mainScrollState = rememberScrollState()
    val topScrollState = rememberScrollState()

    LaunchedEffect(mainDisplayText) {
        mainScrollState.scrollTo(mainScrollState.maxValue)
    }

    LaunchedEffect(topDisplayText) {
        topScrollState.scrollTo(topScrollState.maxValue)
    }

    // Memory State (MC, MR, M+, M-, MS)
    var memoryValue by remember { mutableStateOf<Double?>(null) }

    // State for local calculation history (max 50 operations)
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

    fun tryEvaluateToDouble(expr: String): Double? {
        val trimmed = expr.trim()
        if (trimmed.isEmpty()) return null
        return try {
            val res = ExpressionEvaluator.evaluate(trimmed, emptyMap())
            if (res is EvalResult.Success) res.resultValue else null
        } catch (_: Exception) {
            null
        }
    }

    fun getDisplayDoubleValue(): Double {
        return if (isEvaluated) {
            mainDisplayText.toDoubleOrNull() ?: 0.0
        } else {
            tryEvaluateToDouble(expression)
                ?: expression.toDoubleOrNull()
                ?: tryEvaluateToDouble(mainDisplayText)
                ?: mainDisplayText.toDoubleOrNull()
                ?: 0.0
        }
    }

    fun applyUnaryFunction(type: String) {
        val targetVal = if (isEvaluated) {
            mainDisplayText.toDoubleOrNull()
        } else {
            tryEvaluateToDouble(expression) ?: expression.toDoubleOrNull() ?: mainDisplayText.toDoubleOrNull()
        } ?: 0.0

        val newResultVal = when (type) {
            "1/x" -> if (targetVal == 0.0) null else 1.0 / targetVal
            "x²" -> targetVal * targetVal
            "²√x" -> if (targetVal < 0.0) null else sqrt(targetVal)
            "+/-" -> -targetVal
            "%" -> targetVal / 100.0
            else -> targetVal
        }

        val formattedTarget = formatFullOrScientificNumber(targetVal)

        if (newResultVal == null) {
            topDisplayText = when (type) {
                "1/x" -> "1/($formattedTarget)"
                "²√x" -> "√($formattedTarget)"
                else -> type
            }
            mainDisplayText = if (type == "1/x") "Error (div entre 0)" else "Error (raíz negativa)"
            expression = ""
            isEvaluated = true
        } else {
            val formatted = formatFullOrScientificNumber(newResultVal)
            val stepLabel = when (type) {
                "1/x" -> "1/($formattedTarget)"
                "x²" -> "sqr($formattedTarget)"
                "²√x" -> "√($formattedTarget)"
                "+/-" -> "negate($formattedTarget)"
                "%" -> "$formattedTarget%"
                else -> formatted
            }
            topDisplayText = stepLabel
            mainDisplayText = formatted
            expression = formatted
            isEvaluated = true
        }
    }

    fun extractLastOperatorAndOperand(expr: String): Pair<String, String>? {
        val trimmed = expr.trim()
        if (trimmed.isEmpty()) return null
        val lastOpIndex = trimmed.indexOfLast { it in listOf('+', '-', '×', '÷', '*', '/') }
        if (lastOpIndex <= 0 || lastOpIndex == trimmed.length - 1) return null
        val op = trimmed[lastOpIndex].toString()
        val operand = trimmed.substring(lastOpIndex + 1).trim()
        return if (operand.isNotEmpty()) Pair(op, operand) else null
    }

    fun onButtonClick(symbol: String) {
        when (symbol) {
            "C" -> {
                expression = ""
                topDisplayText = ""
                mainDisplayText = "0"
                isEvaluated = false
                lastOperator = null
                lastOperand = null
            }
            "CE" -> {
                expression = ""
                mainDisplayText = "0"
                isEvaluated = false
            }
            "DEL" -> {
                if (isEvaluated) {
                    if (mainDisplayText.startsWith("Error")) {
                        expression = ""
                        topDisplayText = ""
                        mainDisplayText = "0"
                    } else {
                        expression = mainDisplayText.dropLast(1)
                        mainDisplayText = if (expression.isEmpty()) "0" else expression
                        topDisplayText = ""
                    }
                    isEvaluated = false
                } else if (expression.isNotEmpty()) {
                    expression = expression.dropLast(1)
                    mainDisplayText = if (expression.isEmpty()) "0" else expression
                }
            }
            "." -> {
                if (isEvaluated) {
                    expression = "0."
                    mainDisplayText = "0."
                    isEvaluated = false
                } else {
                    val lastOperatorIndex = expression.indexOfLast { it in listOf('+', '-', '×', '÷', '*', '/') }
                    val currentSegment = if (lastOperatorIndex >= 0) {
                        expression.substring(lastOperatorIndex + 1)
                    } else {
                        expression
                    }
                    if (!currentSegment.contains('.')) {
                        if (currentSegment.isEmpty() || expression.isEmpty() || expression.last() in listOf('+', '-', '×', '÷', '*', '/')) {
                            expression += "0."
                        } else {
                            expression += "."
                        }
                        mainDisplayText = expression
                    }
                }
            }
            "=" -> {
                if (isEvaluated) {
                    if (lastOperator != null && lastOperand != null && !mainDisplayText.startsWith("Error")) {
                        val repeatExpr = "${mainDisplayText} $lastOperator $lastOperand"
                        val computedRes = evaluateFullExpression(repeatExpr)
                        topDisplayText = repeatExpr
                        mainDisplayText = computedRes
                        addHistoryItem(repeatExpr, computedRes)
                        expression = if (computedRes.startsWith("Error")) "" else computedRes
                    }
                } else if (expression.isNotEmpty()) {
                    val opPair = extractLastOperatorAndOperand(expression)
                    if (opPair != null) {
                        lastOperator = opPair.first
                        lastOperand = opPair.second
                    }
                    val computedRes = evaluateFullExpression(expression)
                    topDisplayText = expression
                    mainDisplayText = computedRes
                    addHistoryItem(expression, computedRes)
                    expression = if (computedRes.startsWith("Error")) "" else computedRes
                    isEvaluated = true
                }
            }
            "1/x", "x²", "²√x", "+/-", "%" -> {
                applyUnaryFunction(symbol)
            }
            "+", "-", "×", "÷" -> {
                if (isEvaluated) {
                    expression = if (mainDisplayText.startsWith("Error")) "" else mainDisplayText
                    isEvaluated = false
                }
                if (expression.isNotEmpty()) {
                    val lastChar = expression.last()
                    if (lastChar in listOf('+', '-', '×', '÷')) {
                        expression = expression.dropLast(1) + symbol
                    } else {
                        expression += symbol
                    }
                } else if (symbol == "-") {
                    expression = "-"
                }
                mainDisplayText = expression
            }
            else -> { // Numbers 0-9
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
            .padding(12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Display Card containing History Button & Numbers Display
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
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top Row: History Popup Button & Memory Indicator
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
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (history.isEmpty()) "📜 Historial" else "📜 Historial (${history.size})",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }

                    if (memoryValue != null) {
                        Text(
                            text = "M: ${formatFullOrScientificNumber(memoryValue!!)}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                // Display Area (Top line = Input after =, Bottom line = Input while typing / Answer after =)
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

        // Memory Functions Row (MC, MR, M+, M-, MS)
        val canModifyMemory = !mainDisplayText.startsWith("Error")
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            MemoryButton("MC", enabled = memoryValue != null) { memoryValue = null }
            MemoryButton("MR", enabled = memoryValue != null) {
                memoryValue?.let {
                    val formatted = formatFullOrScientificNumber(it)
                    expression = formatted
                    mainDisplayText = formatted
                    isEvaluated = false
                }
            }
            MemoryButton("M+", enabled = canModifyMemory) {
                val curVal = getDisplayDoubleValue()
                memoryValue = (memoryValue ?: 0.0) + curVal
            }
            MemoryButton("M-", enabled = canModifyMemory) {
                val curVal = getDisplayDoubleValue()
                memoryValue = (memoryValue ?: 0.0) - curVal
            }
            MemoryButton("MS", enabled = canModifyMemory) {
                val curVal = getDisplayDoubleValue()
                memoryValue = curVal
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Keypad Grid (Standard Windows Calculator Layout)
        val buttons = listOf(
            listOf("%", "CE", "C", "DEL"),
            listOf("1/x", "x²", "²√x", "÷"),
            listOf("7", "8", "9", "×"),
            listOf("4", "5", "6", "-"),
            listOf("1", "2", "3", "+"),
            listOf("+/-", "0", ".", "=")
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            buttons.forEach { row ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    row.forEach { symbol ->
                        KeypadButton(
                            symbol = symbol,
                            onClick = { onButtonClick(symbol) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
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
                        text = "Historial de operaciones",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    if (history.isEmpty()) {
                        Text(
                            text = "Sin historial aún. Las últimas 50 operaciones que calcules aparecerán aquí.",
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
private fun MemoryButton(
    label: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    TextButton(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.textButtonColors(
            contentColor = if (enabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
        )
    ) {
        Text(
            text = label,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun KeypadButton(
    symbol: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isOperator = symbol in listOf("÷", "×", "-", "+")
    val isEquals = symbol == "="
    val isSpecialFunc = symbol in listOf("1/x", "x²", "²√x", "%", "CE", "C", "DEL", "+/-")

    when {
        isEquals -> {
            Button(
                onClick = onClick,
                modifier = modifier.height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text(
                    text = symbol,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        symbol == "DEL" -> {
            OutlinedButton(
                onClick = onClick,
                modifier = modifier.height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Backspace,
                    contentDescription = "Borrar",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        else -> {
            OutlinedButton(
                onClick = onClick,
                modifier = modifier.height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (isOperator || isSpecialFunc) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f),
                    contentColor = if (isOperator) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text(
                    text = symbol,
                    fontSize = if (symbol.length > 2) 14.sp else 18.sp,
                    fontWeight = if (isOperator || isSpecialFunc) FontWeight.Bold else FontWeight.SemiBold
                )
            }
        }
    }
}

fun formatFullOrScientificNumber(value: Double): String {
    if (value.isNaN()) return "Error (indefinido)"
    if (value.isInfinite()) return "Error (infinito)"

    val absVal = abs(value)

    // Exponential / Scientific notation ("the thing with the e") for very large or very small numbers
    if (absVal != 0.0 && (absVal >= 1e11 || absVal < 1e-7)) {
        val scFmt = DecimalFormat("0.######E0", DecimalFormatSymbols(Locale.US))
        return scFmt.format(value).replace("E", "e")
    }

    // Exact integer
    if (value % 1.0 == 0.0 && absVal < 1e11) {
        return value.toLong().toString()
    }

    // Standard decimal format showing full precision up to 10 decimals, stripping trailing zeros
    val df = DecimalFormat("0.##########", DecimalFormatSymbols(Locale.US))
    return df.format(value)
}
