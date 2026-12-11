package com.example.umbrella.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.umbrella.R
import com.example.umbrella.components.DashboardPromedioCard
import com.example.umbrella.components.GraficaHistorialCard
import com.example.umbrella.components.MainTitle
import com.example.umbrella.ui.theme.DashboardBlack
import com.example.umbrella.ui.theme.HospitalWhite
import com.example.umbrella.ui.theme.UmbrellaRed
import com.example.umbrella.viewModel.BiometricoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController, bioVM: BiometricoViewModel) {
    val bioList by bioVM.bioList.collectAsState()

    Scaffold(
        containerColor = HospitalWhite,
        topBar = {
            TopAppBar(
                title = { MainTitle(title = "Umbrella Health") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DashboardBlack
                ),
                // Ícono de Umbrella en la esquina superior derecha del Dashboard
                actions = {
                    Image(
                        painter = painterResource(id = R.drawable.umbrella_logo),
                        contentDescription = null,
                        modifier = Modifier
                            .padding(end = 16.dp)
                            .size(34.dp)
                    )
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { navController.navigate("AllView") },
                containerColor = UmbrellaRed,
                contentColor = Color.White
            ) {
                Icon(Icons.AutoMirrored.Filled.List, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Ver registros", fontWeight = FontWeight.Bold)
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(top = 12.dp)
                .fillMaxSize()
        ) {
            DashboardPromedioCard(
                titulo = "Promedio de azúcar en sangre",
                valor = "${"%.1f".format(bioVM.promedioAzucar())} mg/dL",
                subtitulo = "${bioList.size} registros"
            )
            DashboardPromedioCard(
                titulo = "Promedio de presión arterial",
                valor = "${bioVM.promedioPresion()} mmHg",
                subtitulo = "SIS / DIA"
            )
            DashboardPromedioCard(
                titulo = "Promedio de oxigenación",
                valor = "${"%.1f".format(bioVM.promedioOxigenacion())} %",
                subtitulo = "SpO2"
            )

            if (bioList.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                GraficaHistorialCard(registros = bioList)
            }
        }
    }
}