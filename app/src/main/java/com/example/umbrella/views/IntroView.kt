package com.example.umbrella.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bloodtype
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.umbrella.R
import com.example.umbrella.ui.theme.HospitalWhite
import com.example.umbrella.ui.theme.TextDark
import com.example.umbrella.ui.theme.TextGray
import com.example.umbrella.ui.theme.UmbrellaRed
import kotlinx.coroutines.delay

@Composable
fun SplashView(
    onboardingVisto: Boolean?,
    onGoHome: () -> Unit,
    onGoOnboarding: () -> Unit
) {
    LaunchedEffect(onboardingVisto) {
        if (onboardingVisto != null) {
            delay(1500)
            if (onboardingVisto) onGoHome() else onGoOnboarding()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(HospitalWhite),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                painter = painterResource(id = R.drawable.umbrella_logo),
                contentDescription = "Umbrella Health",
                modifier = Modifier.size(110.dp)
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Umbrella Health",
                color = TextDark,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Monitoreo Biométrico",
                color = UmbrellaRed,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
fun OnBoardingView(onFinish: () -> Unit) {
    val paginas = listOf(
        Triple(
            "Azúcar en sangre",
            "Registra y consulta el promedio de tus niveles de glucosa (mg/dL) de forma sencilla.",
            Icons.Default.Bloodtype
        ),
        Triple(
            "Presión arterial",
            "Lleva el control de tu presión sistólica y diastólica con historial por fecha.",
            Icons.Default.Favorite
        ),
        Triple(
            "Oxigenación en sangre",
            "Monitorea tu porcentaje de saturación (SpO2) y visualiza la evolución de tus registros.",
            Icons.Default.MonitorHeart
        )
    )
    val pagerState = rememberPagerState(pageCount = { paginas.size })

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HospitalWhite)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        HorizontalPager(state = pagerState, modifier = Modifier.weight(1f)) { page ->
            val (titulo, desc, icono) = paginas[page]
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    tint = UmbrellaRed,
                    modifier = Modifier.size(96.dp)
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = titulo,
                    color = TextDark,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = desc,
                    color = TextGray,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            repeat(paginas.size) { index ->
                Box(
                    modifier = Modifier
                        .height(8.dp)
                        .width(if (pagerState.currentPage == index) 24.dp else 8.dp)
                        .clip(CircleShape)
                        .background(if (pagerState.currentPage == index) UmbrellaRed else Color.LightGray)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        if (pagerState.currentPage == paginas.lastIndex) {
            Button(
                onClick = onFinish,
                colors = ButtonDefaults.buttonColors(containerColor = UmbrellaRed),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Comenzar", color = Color.White, fontWeight = FontWeight.Bold)
            }
        } else {
            Spacer(modifier = Modifier.height(50.dp))
        }
    }
}