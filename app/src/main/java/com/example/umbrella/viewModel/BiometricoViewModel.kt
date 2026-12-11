package com.example.umbrella.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.umbrella.model.Biometrico
import com.example.umbrella.repository.BiometricoRepository
import com.example.umbrella.state.BiometricoState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class BiometricoViewModel @Inject constructor(
    private val repository: BiometricoRepository
) : ViewModel() {

    private val _bioList = MutableStateFlow<List<Biometrico>>(emptyList())
    val bioList = _bioList.asStateFlow()

    var state by mutableStateOf(BiometricoState())
        private set

    init {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getAllBiometricos().collect { items ->
                _bioList.value = items
            }
        }
    }

    fun onAzucarChange(value: String) { state = state.copy(azucar = value) }
    fun onSistolicaChange(value: String) { state = state.copy(sistolica = value) }
    fun onDiastolicaChange(value: String) { state = state.copy(diastolica = value) }
    fun onOxigenacionChange(value: String) { state = state.copy(oxigenacion = value) }

    fun prepararFormulario(id: Long) {
        if (id == 0L) {
            val hoy = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
            state = BiometricoState(fecha = hoy)
        } else {
            viewModelScope.launch {
                repository.getBiometricoById(id).collect { item ->
                    item?.let {
                        state = BiometricoState(
                            azucar = it.azucar.toString(),
                            sistolica = it.sistolica.toString(),
                            diastolica = it.diastolica.toString(),
                            oxigenacion = it.oxigenacion.toString(),
                            fecha = it.fecha
                        )
                    }
                }
            }
        }
    }

    fun addBiometrico(item: Biometrico) = viewModelScope.launch { repository.addBiometrico(item) }
    fun updateBiometrico(item: Biometrico) = viewModelScope.launch { repository.updateBiometrico(item) }
    fun deleteBiometrico(item: Biometrico) = viewModelScope.launch { repository.deleteBiometrico(item) }

    fun promedioAzucar(): Double =
        _bioList.value.takeIf { it.isNotEmpty() }?.map { it.azucar }?.average() ?: 0.0

    fun promedioOxigenacion(): Double =
        _bioList.value.takeIf { it.isNotEmpty() }?.map { it.oxigenacion }?.average() ?: 0.0

    fun promedioPresion(): String {
        val lista = _bioList.value
        if (lista.isEmpty()) return "0/0"
        val sis = lista.map { it.sistolica }.average().toInt()
        val dia = lista.map { it.diastolica }.average().toInt()
        return "$sis/$dia"
    }

    fun precargarDatosIniciales() {
        viewModelScope.launch {
            if (_bioList.value.isEmpty()) {
                val muestrasIniciales = listOf(
                    Biometrico(azucar = 168.0, sistolica = 145, diastolica = 92, oxigenacion = 94.0, fecha = "05/12/2026"),
                    Biometrico(azucar = 112.0, sistolica = 130, diastolica = 85, oxigenacion = 89.5, fecha = "06/12/2026"),
                    Biometrico(azucar = 92.0, sistolica = 118, diastolica = 76, oxigenacion = 98.5, fecha = "07/12/2026"),
                    Biometrico(azucar = 105.0, sistolica = 122, diastolica = 80, oxigenacion = 97.0, fecha = "08/12/2026"),
                    Biometrico(azucar = 110.0, sistolica = 120, diastolica = 78, oxigenacion = 96.5, fecha = "09/12/2026")
                )
                muestrasIniciales.forEach { registro ->
                    repository.addBiometrico(registro)
                }
            }
        }
    }
}