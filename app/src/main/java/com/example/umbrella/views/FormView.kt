package com.example.umbrella.views

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.umbrella.components.MainIconButton
import com.example.umbrella.components.MainTextField
import com.example.umbrella.components.MainTitle
import com.example.umbrella.model.Biometrico
import com.example.umbrella.ui.theme.DashboardBlack
import com.example.umbrella.viewModel.BiometricoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormView(
    navController: NavController,
    bioVM: BiometricoViewModel,
    id: Long
) {
    val state = bioVM.state

    LaunchedEffect(Unit) {
        bioVM.prepararFormulario(id)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    MainTitle(title = if (id == 0L) "Nuevo registro" else "Editar registro")
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = DashboardBlack
                ),
                navigationIcon = {
                    MainIconButton(icon = Icons.AutoMirrored.Filled.ArrowBack) {
                        navController.popBackStack()
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).padding(top = 30.dp).fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            MainTextField(
                value = state.sistolica,
                onValueChange = { bioVM.onSistolicaChange(it) },
                label = "Presión Sistólica (ej. 120)",
                keyboardType = KeyboardType.Number
            )
            MainTextField(
                value = state.diastolica,
                onValueChange = { bioVM.onDiastolicaChange(it) },
                label = "Presión Diastólica (ej. 80)",
                keyboardType = KeyboardType.Number
            )
            MainTextField(
                value = state.oxigenacion,
                onValueChange = { bioVM.onOxigenacionChange(it) },
                label = "Oxigenación en Sangre (%)",
                keyboardType = KeyboardType.Decimal
            )
            MainTextField(
                value = state.azucar,
                onValueChange = { bioVM.onAzucarChange(it) },
                label = "Azúcar en Sangre (mg/dL)",
                keyboardType = KeyboardType.Decimal
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val azucarVal = state.azucar.toDoubleOrNull() ?: return@Button
                    val sisVal = state.sistolica.toIntOrNull() ?: return@Button
                    val diaVal = state.diastolica.toIntOrNull() ?: return@Button
                    val oxiVal = state.oxigenacion.toDoubleOrNull() ?: return@Button

                    val registro = Biometrico(
                        id = id,
                        azucar = azucarVal,
                        sistolica = sisVal,
                        diastolica = diaVal,
                        oxigenacion = oxiVal,
                        fecha = state.fecha
                    )

                    if (id == 0L) {
                        bioVM.addBiometrico(registro)
                    } else {
                        bioVM.updateBiometrico(registro)
                    }
                    navController.popBackStack()
                }
            ) {
                Text(text = if (id == 0L) "Guardar" else "Guardar Cambios")
            }
        }
    }
}