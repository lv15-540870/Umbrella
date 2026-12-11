package com.example.umbrella.views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.umbrella.components.BiometricoCard
import com.example.umbrella.components.FloatButton
import com.example.umbrella.components.MainIconButton
import com.example.umbrella.components.MainTitle
import com.example.umbrella.ui.theme.DashboardBlack
import com.example.umbrella.viewModel.BiometricoViewModel
import me.saket.swipe.SwipeAction
import me.saket.swipe.SwipeableActionsBox

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllView(navController: NavController, bioVM: BiometricoViewModel) {
    val bioList by bioVM.bioList.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { MainTitle(title = "Historial registros") },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = DashboardBlack
                ),
                navigationIcon = {
                    MainIconButton(icon = Icons.AutoMirrored.Filled.ArrowBack) {
                        navController.popBackStack()
                    }
                }
            )
        },
        floatingActionButton = {
            FloatButton {
                navController.navigate("FormView/0")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            LazyColumn {
                items(bioList) { item ->
                    val delete = SwipeAction(
                        icon = rememberVectorPainter(Icons.Default.Delete),
                        background = Color.Red,
                        onSwipe = { bioVM.deleteBiometrico(item) }
                    )
                    SwipeableActionsBox(endActions = listOf(delete), swipeThreshold = 200.dp) {
                        BiometricoCard(item = item) {
                            navController.navigate("FormView/${item.id}")
                        }
                    }
                }
            }
        }
    }
}