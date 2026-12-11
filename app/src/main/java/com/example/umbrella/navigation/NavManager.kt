package com.example.umbrella.navigation

import android.content.Context
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.umbrella.viewModel.BiometricoViewModel
import com.example.umbrella.views.*
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope

val Context.dataStore by preferencesDataStore(name = "umbrella_prefs")

val ONBOARDING_KEY = booleanPreferencesKey("onboarding_visto")

@Composable
fun NavManager(bioVM: BiometricoViewModel) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var onboardingVisto by remember { mutableStateOf<Boolean?>(null) }

    LaunchedEffect(Unit) {
        onboardingVisto = context.dataStore.data.map { it[ONBOARDING_KEY] ?: false }.first()
    }

    NavHost(navController = navController, startDestination = "Splash") {
        composable("Splash") {
            SplashView(
                onboardingVisto = onboardingVisto,
                onGoHome = {
                    navController.navigate("Home") { popUpTo("Splash") { inclusive = true } }
                },
                onGoOnboarding = {
                    navController.navigate("OnBoarding") { popUpTo("Splash") { inclusive = true } }
                }
            )
        }
        composable("OnBoarding") {
            OnBoardingView(
                onFinish = {
                    scope.launch {
                        context.dataStore.edit { prefs ->
                            prefs[ONBOARDING_KEY] = true
                        }
                        bioVM.precargarDatosIniciales() // <-- Inserta los 5 registros de prueba en Room
                        navController.navigate("Home") {
                            popUpTo("OnBoarding") { inclusive = true }
                        }
                    }
                }
            )
        }
        composable("Home") {
            HomeView(navController, bioVM)
        }
        composable("AllView") {
            AllView(navController, bioVM)
        }
        composable(
            route = "FormView/{id}",
            arguments = listOf(navArgument("id") { type = NavType.LongType })
        ) {
            val id = it.arguments?.getLong("id") ?: 0L
            FormView(navController, bioVM, id)
        }
    }
}