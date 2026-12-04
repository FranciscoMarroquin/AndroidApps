package com.atom.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.atom.myapp.model.RegistroSalud
import com.atom.myapp.data.SaludStore
import com.atom.myapp.ui.theme.MyAppTheme
import com.atom.myapp.views.*
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyAppTheme {
                MainSaludApp()
            }
        }
    }
}

@Composable
fun MainSaludApp() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val saludStore = remember { SaludStore(context) }

    val onboardingVisto by saludStore.onboardingVisto.collectAsState(initial = false)
    val listaRegistros by saludStore.listaRegistros.collectAsState(initial = emptyList())

    var pantallaActual by remember { mutableStateOf("splash") }
    var registroSeleccionado by remember { mutableStateOf<RegistroSalud?>(null) }

    val (promPresion, promOxigeno, promAzucar) = remember(listaRegistros) {
        calcularPromedios(listaRegistros)
    }

    // Reinicia el estado de onboarding al abrir la app para ver el tutorial de nuevo
    LaunchedEffect(Unit) {
        saludStore.setOnboardingVisto(false)
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Crossfade(targetState = pantallaActual, label = "screenTransition") { pantalla ->
            when (pantalla) {
                "splash" -> SplashScreen(
                    onTimeout = {
                        pantallaActual = if (onboardingVisto) "home" else "onboarding"
                    }
                )

                "onboarding" -> OnboardingScreen(
                    onComenzar = {
                        scope.launch {
                            saludStore.setOnboardingVisto(true)
                            pantallaActual = "home"
                        }
                    }
                )

                "home" -> HomeScreen(
                    promPresion = promPresion,
                    promOxigeno = promOxigeno,
                    promAzucar = promAzucar,
                    onIrAHistorial = { pantallaActual = "historial" }
                )

                "historial" -> HistorialScreen(
                    lista = listaRegistros,
                    onAgregarClick = { pantallaActual = "agregar" },
                    onDetalleClick = { registro ->
                        registroSeleccionado = registro
                        pantallaActual = "detalle"
                    },
                    onEliminarClick = { id ->
                        scope.launch {
                            saludStore.eliminarRegistro(id)
                        }
                    },
                    onVolverHome = { pantallaActual = "home" }
                )

                "detalle" -> registroSeleccionado?.let { registro ->
                    DetalleScreen(
                        registro = registro,
                        onEditarClick = {
                            pantallaActual = "editar"
                        },
                        onEliminarClick = {
                            scope.launch {
                                saludStore.eliminarRegistro(registro.id)
                                pantallaActual = "historial"
                            }
                        },
                        onVolverClick = { pantallaActual = "historial" }
                    )
                }

                "agregar" -> AgregarScreen(
                    onGuardarClick = { presion, oxigeno, azucar, fecha ->
                        val nuevo = RegistroSalud(presion = presion, oxigeno = oxigeno, azucar = azucar, fecha = fecha)
                        scope.launch {
                            saludStore.agregarRegistro(nuevo)
                            pantallaActual = "historial"
                        }
                    },
                    onVolverClick = { pantallaActual = "historial" }
                )

                "editar" -> registroSeleccionado?.let { registro ->
                    EditarScreen(
                        registro = registro,
                        onGuardarClick = { editado ->
                            scope.launch {
                                saludStore.actualizarRegistro(editado)
                                pantallaActual = "historial"
                            }
                        },
                        onVolverClick = { pantallaActual = "detalle" }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainSaludAppPreview() {
    MyAppTheme {
        MainSaludApp()
    }
}
