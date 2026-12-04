package com.atom.myapp.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.atom.myapp.data.SaludStore
import com.atom.myapp.model.RegistroSalud
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SaludViewModel(application: Application) : AndroidViewModel(application) {
    private val saludStore = SaludStore(application)

    val onboardingVisto: StateFlow<Boolean> = saludStore.onboardingVisto.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = false
    )

    val listaRegistros: StateFlow<List<RegistroSalud>> = saludStore.listaRegistros.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun setOnboardingVisto(visto: Boolean) {
        viewModelScope.launch {
            saludStore.setOnboardingVisto(visto)
        }
    }

    fun agregarRegistro(nuevo: RegistroSalud) {
        viewModelScope.launch {
            saludStore.agregarRegistro(nuevo)
        }
    }

    fun actualizarRegistro(editado: RegistroSalud) {
        viewModelScope.launch {
            saludStore.actualizarRegistro(editado)
        }
    }

    fun eliminarRegistro(id: String) {
        viewModelScope.launch {
            saludStore.eliminarRegistro(id)
        }
    }

    fun calcularPromedios(lista: List<RegistroSalud>): Triple<Double, Double, Double> {
        if (lista.isEmpty()) return Triple(0.0, 0.0, 0.0)
        val promPresion = lista.map { it.presion }.average()
        val promOxigeno = lista.map { it.oxigeno }.average()
        val promAzucar = lista.map { it.azucar }.average()
        return Triple(promPresion, promOxigeno, promAzucar)
    }
}
