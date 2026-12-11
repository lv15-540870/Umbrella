package com.example.umbrella.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.umbrella.model.Biometrico
import com.example.umbrella.ui.theme.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items

@Composable
fun MainTitle(title: String) {
    Text(text = title, color = Color.White, fontWeight = FontWeight.Bold)
}

@Composable
fun MainTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    keyboardType: KeyboardType = KeyboardType.Number
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        singleLine = true,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 30.dp)
            .padding(bottom = 15.dp)
    )
}

@Composable
fun BiometricoCard(item: Biometrico, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(CardWhite)
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(15.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Fecha: ${item.fecha}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextDark)
                Text(
                    text = if (item.azucar > 140 || item.oxigenacion < 92) "Fuera de rango" else "Normal",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (item.azucar > 140 || item.oxigenacion < 92) UmbrellaRed else BioGreen
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.MonitorHeart, contentDescription = null, tint = UmbrellaRed, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Azúcar: ${item.azucar} mg/dL  |  Presión: ${item.sistolica}/${item.diastolica}  |  SpO2: ${item.oxigenacion}%",
                    fontSize = 13.sp,
                    color = TextDark
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(modifier = Modifier.fillMaxWidth(), thickness = 1.dp, color = Color(0xFFE0E4E8))
        }
    }
}

@Composable
fun DashboardPromedioCard(titulo: String, valor: String, subtitulo: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        border = BorderStroke(1.dp, Color(0xFFE0E4E8)),
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(titulo, color = TextGray, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                Text(valor, color = TextDark, fontSize = 26.sp, fontWeight = FontWeight.Bold)
            }
            Text(subtitulo, color = UmbrellaRed, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun GraficaHistorialCard(registros: List<Biometrico>) {
    Card(
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        border = BorderStroke(1.dp, Color(0xFFE0E4E8)),
        shape = RoundedCornerShape(10.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .height(170.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "Historial de glucosa (mg/dL)",
                color = TextGray,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.spacedBy(18.dp),
                verticalAlignment = Alignment.Bottom,
                contentPadding = PaddingValues(horizontal = 8.dp)
            ) {
                items(registros.reversed()) { item ->
                    val altura = ((item.azucar / 200.0).coerceIn(0.15, 1.0) * 70).dp
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${item.azucar.toInt()}",
                            fontSize = 10.sp,
                            color = TextDark
                        )
                        Box(
                            modifier = Modifier
                                .width(22.dp)
                                .height(altura)
                                .background(
                                    color = if (item.azucar > 140) UmbrellaRed else BioGreen,
                                    shape = RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp)
                                )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.fecha.take(5),
                            fontSize = 9.sp,
                            color = TextGray
                        )
                    }
                }
            }
        }
    }
}
