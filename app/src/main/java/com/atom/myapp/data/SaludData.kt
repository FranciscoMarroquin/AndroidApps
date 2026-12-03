package com.atom.myapp.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

data class RegistroSalud(
    val id: String = UUID.randomUUID().toString(),
    val presion: Double,
    val oxigeno: Double,
    val azucar: Double,
    val fecha: String = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())
)

private val Context.saludDataStore by preferencesDataStore(name = "salud_prefs")

class SaludStore(private val context: Context) {
    private val gson = Gson()

    companion object {
        val KEY_ONBOARDING = booleanPreferencesKey("onboarding_visto")
        val KEY_REGISTROS = stringPreferencesKey("lista_registros_json")
    }

    val onboardingVisto: Flow<Boolean> = context.saludDataStore.data.map { prefs ->
        prefs[KEY_ONBOARDING] ?: false
    }

    val listaRegistros: Flow<List<RegistroSalud>> = context.saludDataStore.data.map { prefs ->
        val json = prefs[KEY_REGISTROS] ?: ""
        if (json.isEmpty()) {
            // Datos iniciales de prueba por defecto
            listOf(
                RegistroSalud(presion = 120.0, oxigeno = 98.0, azucar = 95.0),
                RegistroSalud(presion = 118.0, oxigeno = 97.0, azucar = 100.0)
            )
        } else {
            val type = object : TypeToken<List<RegistroSalud>>() {}.type
            try {
                gson.fromJson(json, type) ?: emptyList()
            } catch (e: Exception) {
                emptyList()
            }
        }
    }

    suspend fun setOnboardingVisto(visto: Boolean) {
        context.saludDataStore.edit { prefs ->
            prefs[KEY_ONBOARDING] = visto
        }
    }

    suspend fun agregarRegistro(nuevo: RegistroSalud) {
        context.saludDataStore.edit { prefs ->
            val jsonActual = prefs[KEY_REGISTROS] ?: ""
            val type = object : TypeToken<List<RegistroSalud>>() {}.type
            val lista = if (jsonActual.isNotEmpty()) {
                try { gson.fromJson<List<RegistroSalud>>(jsonActual, type).toMutableList() } catch (e: Exception) { mutableListOf() }
            } else {
                mutableListOf(
                    RegistroSalud(presion = 120.0, oxigeno = 98.0, azucar = 95.0),
                    RegistroSalud(presion = 118.0, oxigeno = 97.0, azucar = 100.0)
                )
            }
            lista.add(0, nuevo) // Agregar al inicio
            prefs[KEY_REGISTROS] = gson.toJson(lista)
        }
    }

    suspend fun actualizarRegistro(editado: RegistroSalud) {
        context.saludDataStore.edit { prefs ->
            val jsonActual = prefs[KEY_REGISTROS] ?: ""
            val type = object : TypeToken<List<RegistroSalud>>() {}.type
            val lista = if (jsonActual.isNotEmpty()) {
                try { gson.fromJson<List<RegistroSalud>>(jsonActual, type).toMutableList() } catch (e: Exception) { mutableListOf() }
            } else {
                mutableListOf()
            }
            val index = lista.indexOfFirst { it.id == editado.id }
            if (index != -1) {
                lista[index] = editado
                prefs[KEY_REGISTROS] = gson.toJson(lista)
            }
        }
    }

    suspend fun eliminarRegistro(id: String) {
        context.saludDataStore.edit { prefs ->
            val jsonActual = prefs[KEY_REGISTROS] ?: ""
            val type = object : TypeToken<List<RegistroSalud>>() {}.type
            val lista = if (jsonActual.isNotEmpty()) {
                try { gson.fromJson<List<RegistroSalud>>(jsonActual, type).toMutableList() } catch (e: Exception) { mutableListOf() }
            } else {
                mutableListOf()
            }
            lista.removeAll { it.id == id }
            prefs[KEY_REGISTROS] = gson.toJson(lista)
        }
    }
}
