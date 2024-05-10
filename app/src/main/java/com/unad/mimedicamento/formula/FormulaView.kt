package com.unad.mimedicamento.formula

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.unad.mimedicamento.R
import com.unad.mimedicamento.ui.theme.Typography

@Composable
fun Formula(modifier: Modifier) {
    val formulas = remember { mutableStateListOf("Fórmula 1", "Fórmula 2", "Fórmula 3") }
    var showDialog by rememberSaveable { mutableStateOf(false) }
    var newFormula by rememberSaveable { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Mis fórmulas", style = Typography.displayMedium)
    }

    Spacer(modifier = Modifier.height(8.dp))

    LazyColumn(
        modifier = modifier.padding(16.dp)
    ) {
        items(formulas.size) { index ->
            val formula = formulas[index]
            FormulaItem(formula)
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.BottomEnd
    ) {
        FloatingActionButton(
            onClick = { showDialog = true },
            modifier = Modifier.padding(16.dp)
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Agregar fórmula")
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Agregar nueva fórmula") },
            text = {
                TextField(
                    value = newFormula,
                    onValueChange = { newvalue: String -> newFormula = newvalue },
                    label = { Text("Nombre del Medicamento") },
                    singleLine = true,
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        formulas.add(newFormula)
                        newFormula = ""
                        showDialog = false
                    }
                ) {
                    Text("Agregar")
                }
            },
            dismissButton = {
                Button(
                    onClick = { showDialog = false }
                ) {
                    Text("Cancelar")
                }
            }
        )
    }
}
@Composable
fun FormulaItem(formula: String) {
    ListItem(
        headlineContent = { Text(text = formula, style = Typography.bodyMedium) },
        leadingContent = {
            Icon( painterResource(R.drawable.medication_24dp), contentDescription = "Fórmula")
        }
    )
}