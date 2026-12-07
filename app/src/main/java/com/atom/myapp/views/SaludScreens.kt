package com.atom.myapp.views

import android.widget.Toast
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.atom.myapp.R
import com.atom.myapp.components.DashboardCard
import com.atom.myapp.components.TablasReferenciaDialog
import com.atom.myapp.model.RegistroSalud
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

fun calcularPromedios(lista: List<RegistroSalud>): Triple<Double, Double, Double> {
    if (lista.isEmpty()) return Triple(0.0, 0.0, 0.0)
    val promPresion = lista.map { it.presion }.average()
    val promOxigeno = lista.map { it.oxigeno }.average()
    val promAzucar = lista.map { it.azucar }.average()
    return Triple(promPresion, promOxigeno, promAzucar)
}

// 1. SPLASH SCREEN (con el logo de la mano con corazón)
@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    var startAnimation by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (startAnimation) 1.1f else 0.5f,
        animationSpec = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
        label = "scale"
    )
    val alpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 1000),
        label = "alpha"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(2200)
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE0F2F1)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .scale(scale)
                .alpha(alpha)
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo_salud),
                contentDescription = "Logo Salud",
                modifier = Modifier
                    .size(160.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "App Salud",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF004D40)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Monitoreo de Signos Vitales",
                fontSize = 16.sp,
                color = Color(0xFF00796B)
            )
        }
    }
}

// 2. ONBOARDING
@Composable
fun OnboardingScreen(onComenzar: () -> Unit) {
    val scope = rememberCoroutineScope()
    val pagerState = rememberPagerState(pageCount = { 3 })

    val titulos = listOf(
        "Tu Espacio de Salud Personal",
        "Monitoreo de Vitales",
        "Cuida tu Bienestar"
    )
    val descripciones = listOf(
        "Lleva un seguimiento diario, cómodo y seguro de tus datos médicos en un solo lugar.",
        "Registra fácilmente tu Presión Arterial, Nivel de Glucosa y Oxigenación en Sangre.",
        "Calcula tus promedios automáticamente y mantén tu historial de salud siempre al alcance."
    )
    val iconos = listOf(
        Icons.Default.MedicalServices,
        Icons.Default.Favorite,
        Icons.Default.Timeline
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F0FE))
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        imageVector = iconos[page],
                        contentDescription = null,
                        tint = Color(0xFF1976D2),
                        modifier = Modifier.size(140.dp)
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    Text(
                        text = titulos[page],
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0D47A1),
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = descripciones[page],
                        fontSize = 16.sp,
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                repeat(3) { index ->
                    Box(
                        modifier = Modifier
                            .padding(4.dp)
                            .size(width = if (index == pagerState.currentPage) 24.dp else 10.dp, height = 10.dp)
                            .clip(CircleShape)
                            .background(if (index == pagerState.currentPage) Color(0xFF1976D2) else Color.LightGray)
                    )
                }
            }

            Button(
                onClick = {
                    if (pagerState.currentPage < 2) {
                        scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                    } else {
                        onComenzar()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
            ) {
                Text(
                    text = if (pagerState.currentPage == 2) "Entrar al Dashboard" else "Siguiente",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

// 3. HOME (DASHBOARD)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    promPresion: Double,
    promOxigeno: Double,
    promAzucar: Double,
    onIrAHistorial: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("App Salud", fontWeight = FontWeight.Bold, color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFF1976D2))
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onIrAHistorial,
                containerColor = Color(0xFFD32F2F),
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = "Ir a historial",
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "Salud habitual",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF004D40)
            )

            DashboardCard(
                titulo = "Promedio Azúcar",
                valor = "%.1f mg/dL".format(promAzucar),
                colorFondo = Color(0xFFE3F2FD),
                colorTexto = Color(0xFF0D47A1)
            )

            DashboardCard(
                titulo = "Promedio de Presión",
                valor = "%.1f mmHg".format(promPresion),
                colorFondo = Color(0xFFE8F5E9),
                colorTexto = Color(0xFF1B5E20)
            )

            DashboardCard(
                titulo = "Oxígeno en Sangre (%)",
                valor = "%.1f %%".format(promOxigeno),
                colorFondo = Color(0xFFFFF3E0),
                colorTexto = Color(0xFFE65100)
            )
        }
    }
}

@Composable
fun DashboardCard(
    titulo: String,
    valor: String,
    colorFondo: Color,
    colorTexto: Color,
    icono: ImageVector
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp),
        colors = CardDefaults.cardColors(containerColor = colorFondo),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(text = titulo, fontSize = 16.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(6.dp))
                Text(text = valor, fontSize = 26.sp, color = colorTexto, fontWeight = FontWeight.Bold)
            }
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = colorTexto,
                modifier = Modifier.size(36.dp)
            )
        }
    }
}

fun obtenerNombreMesAño(fechaStr: String): String {
    return try {
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        val date = sdf.parse(fechaStr)
        val formatMes = SimpleDateFormat("MMMM yyyy", Locale("es", "ES"))
        date?.let { formatMes.format(it).replaceFirstChar { c -> c.uppercase() } } ?: "Otros Registros"
    } catch (e: Exception) {
        "Otros Registros"
    }
}

// 4. ALL (HISTORIAL DE REGISTROS AGRUPADO POR MES)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialScreen(
    lista: List<RegistroSalud>,
    onAgregarClick: () -> Unit,
    onDetalleClick: (RegistroSalud) -> Unit,
    onEliminarClick: (String) -> Unit,
    onVolverHome: () -> Unit
) {
    val registrosAgrupados = remember(lista) {
        lista.groupBy { obtenerNombreMesAño(it.fecha) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Historial", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onVolverHome) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1976D2),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAgregarClick,
                containerColor = Color(0xFF1976D2),
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar Registro")
            }
        }
    ) { padding ->
        if (lista.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No hay registros guardados.\nPresiona + para agregar uno.", textAlign = TextAlign.Center, color = Color.Gray)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                registrosAgrupados.forEach { (mesAño, registrosDelMes) ->
                    item(key = "header_$mesAño") {
                        Text(
                            text = mesAño,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0D47A1),
                            modifier = Modifier.padding(top = 10.dp, bottom = 4.dp)
                        )
                    }

                    items(registrosDelMes, key = { it.id }) { registro ->
                        val dismissState = rememberSwipeToDismissBoxState(
                            confirmValueChange = { value ->
                                if (value == SwipeToDismissBoxValue.EndToStart || value == SwipeToDismissBoxValue.StartToEnd) {
                                    onEliminarClick(registro.id)
                                    true
                                } else {
                                    false
                                }
                            }
                        )

                        SwipeToDismissBox(
                            state = dismissState,
                            backgroundContent = {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(Color(0xFFD32F2F), RoundedCornerShape(12.dp))
                                        .padding(horizontal = 20.dp),
                                    contentAlignment = Alignment.CenterEnd
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.White)
                                }
                            }
                        ) {
                            Card(
                                onClick = { onDetalleClick(registro) },
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = Color.White),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(text = "Fecha: ${registro.fecha}", fontSize = 12.sp, color = Color.Gray)
                                        Text(text = "Ver Detalle", fontSize = 12.sp, color = Color(0xFF1976D2), fontWeight = FontWeight.Bold)
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text("Presión: ${registro.presion}", fontWeight = FontWeight.Bold)
                                        Text("Oxígeno: ${registro.oxigeno}%", fontWeight = FontWeight.Bold)
                                        Text("Azúcar: ${registro.azucar}", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// 5. DETALLE DE REGISTRO
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreen(
    registro: RegistroSalud,
    onEditarClick: () -> Unit,
    onEliminarClick: () -> Unit,
    onVolverClick: () -> Unit
) {
    var verTablasDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del Registro", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onVolverClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1976D2),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F0FE)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(text = "Fecha del registro:", fontSize = 14.sp, color = Color.Gray)
                    Text(text = registro.fecha, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0D47A1))

                    HorizontalDivider()

                    Text(text = "Presión Arterial: ${registro.presion} mmHg", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    Text(text = "Oxígeno en Sangre: ${registro.oxigeno} %", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                    Text(text = "Azúcar (Glucosa): ${registro.azucar} mg/dL", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            OutlinedButton(
                onClick = { verTablasDialog = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ver Tablas de Valores Normales", color = Color(0xFF1976D2), fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onEditarClick,
                    modifier = Modifier.weight(1f).height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
                ) {
                    Text("EDITAR", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onEliminarClick,
                    modifier = Modifier.weight(1f).height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
                ) {
                    Text("ELIMINAR", fontWeight = FontWeight.Bold)
                }
            }
        }
    }

    if (verTablasDialog) {
        TablasReferenciaDialog(onDismiss = { verTablasDialog = false })
    }
}

// SELECTOR DE FECHA CON CALENDARIO Y HORA AUTOMÁTICA
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DateSelector(
    fechaActual: String,
    onFechaSeleccionada: (String) -> Unit
) {
    var mostrarPicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = System.currentTimeMillis()
    )

    Card(
        onClick = { mostrarPicker = true },
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("FECHA Y HORA (TOCA PARA CAMBIAR FECHA)", fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(fechaActual, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0D47A1))
            }
            Icon(Icons.Default.DateRange, contentDescription = "Seleccionar fecha", tint = Color(0xFF1976D2))
        }
    }

    if (mostrarPicker) {
        DatePickerDialog(
            onDismissRequest = { mostrarPicker = false },
            confirmButton = {
                TextButton(onClick = {
                    mostrarPicker = false
                    datePickerState.selectedDateMillis?.let { millis ->
                        val dateStr = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date(millis))
                        val timeStr = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
                        onFechaSeleccionada("$dateStr $timeStr")
                    }
                }) {
                    Text("OK", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarPicker = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}

// 6. ADD (AGREGAR REGISTRO CON SLIDERS)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgregarScreen(
    onGuardarClick: (Double, Double, Double, String) -> Unit,
    onVolverClick: () -> Unit
) {
    var presionVal by remember { mutableFloatStateOf(120f) }
    var oxigenoVal by remember { mutableFloatStateOf(98f) }
    var azucarVal by remember { mutableFloatStateOf(95f) }
    var fechaInput by remember { mutableStateOf(SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())) }
    var verTablasDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agregar Registro", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onVolverClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1976D2),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Slider Presión
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("PRESIÓN ARTERIAL", fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                        Text("${presionVal.toInt()} mmHg", fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32), fontSize = 18.sp)
                    }
                    Slider(
                        value = presionVal,
                        onValueChange = { presionVal = it },
                        valueRange = 70f..200f,
                        colors = SliderDefaults.colors(thumbColor = Color(0xFF2E7D32), activeTrackColor = Color(0xFF2E7D32))
                    )
                }
            }

            // Slider Oxígeno
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("OXÍGENO EN SANGRE", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                        Text("${oxigenoVal.toInt()} %", fontWeight = FontWeight.Bold, color = Color(0xFFEF6C00), fontSize = 18.sp)
                    }
                    Slider(
                        value = oxigenoVal,
                        onValueChange = { oxigenoVal = it },
                        valueRange = 70f..100f,
                        colors = SliderDefaults.colors(thumbColor = Color(0xFFEF6C00), activeTrackColor = Color(0xFFEF6C00))
                    )
                }
            }

            // Slider Azúcar
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("AZÚCAR (GLUCOSA)", fontWeight = FontWeight.Bold, color = Color(0xFF0D47A1))
                        Text("${azucarVal.toInt()} mg/dL", fontWeight = FontWeight.Bold, color = Color(0xFF1565C0), fontSize = 18.sp)
                    }
                    Slider(
                        value = azucarVal,
                        onValueChange = { azucarVal = it },
                        valueRange = 40f..300f,
                        colors = SliderDefaults.colors(thumbColor = Color(0xFF1565C0), activeTrackColor = Color(0xFF1565C0))
                    )
                }
            }

            DateSelector(
                fechaActual = fechaInput,
                onFechaSeleccionada = { fechaInput = it }
            )

            OutlinedButton(
                onClick = { verTablasDialog = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ver Tablas de Valores Normales", color = Color(0xFF1976D2), fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    onGuardarClick(presionVal.toDouble().toInt().toDouble(), oxigenoVal.toDouble().toInt().toDouble(), azucarVal.toDouble().toInt().toDouble(), fechaInput)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
            ) {
                Text("GUARDAR REGISTRO", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }

    if (verTablasDialog) {
        TablasReferenciaDialog(onDismiss = { verTablasDialog = false })
    }
}

// 7. EDIT (EDITAR REGISTRO CON SLIDERS)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarScreen(
    registro: RegistroSalud,
    onGuardarClick: (RegistroSalud) -> Unit,
    onVolverClick: () -> Unit
) {
    var presionVal by remember { mutableFloatStateOf(registro.presion.toFloat()) }
    var oxigenoVal by remember { mutableFloatStateOf(registro.oxigeno.toFloat()) }
    var azucarVal by remember { mutableFloatStateOf(registro.azucar.toFloat()) }
    var fechaInput by remember { mutableStateOf(registro.fecha) }
    var verTablasDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editar Registro", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onVolverClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1976D2),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Slider Presión
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("PRESIÓN ARTERIAL", fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20))
                        Text("${presionVal.toInt()} mmHg", fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32), fontSize = 18.sp)
                    }
                    Slider(
                        value = presionVal,
                        onValueChange = { presionVal = it },
                        valueRange = 70f..200f,
                        colors = SliderDefaults.colors(thumbColor = Color(0xFF2E7D32), activeTrackColor = Color(0xFF2E7D32))
                    )
                }
            }

            // Slider Oxígeno
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3E0)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("OXÍGENO EN SANGRE", fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                        Text("${oxigenoVal.toInt()} %", fontWeight = FontWeight.Bold, color = Color(0xFFEF6C00), fontSize = 18.sp)
                    }
                    Slider(
                        value = oxigenoVal,
                        onValueChange = { oxigenoVal = it },
                        valueRange = 70f..100f,
                        colors = SliderDefaults.colors(thumbColor = Color(0xFFEF6C00), activeTrackColor = Color(0xFFEF6C00))
                    )
                }
            }

            // Slider Azúcar
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("AZÚCAR (GLUCOSA)", fontWeight = FontWeight.Bold, color = Color(0xFF0D47A1))
                        Text("${azucarVal.toInt()} mg/dL", fontWeight = FontWeight.Bold, color = Color(0xFF1565C0), fontSize = 18.sp)
                    }
                    Slider(
                        value = azucarVal,
                        onValueChange = { azucarVal = it },
                        valueRange = 40f..300f,
                        colors = SliderDefaults.colors(thumbColor = Color(0xFF1565C0), activeTrackColor = Color(0xFF1565C0))
                    )
                }
            }

            DateSelector(
                fechaActual = fechaInput,
                onFechaSeleccionada = { fechaInput = it }
            )

            OutlinedButton(
                onClick = { verTablasDialog = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ver Tablas de Valores Normales", color = Color(0xFF1976D2), fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    onGuardarClick(
                        registro.copy(
                            presion = presionVal.toInt().toDouble(),
                            oxigeno = oxigenoVal.toInt().toDouble(),
                            azucar = azucarVal.toInt().toDouble(),
                            fecha = fechaInput
                        )
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
            ) {
                Text("GUARDAR CAMBIOS", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }

    if (verTablasDialog) {
        TablasReferenciaDialog(onDismiss = { verTablasDialog = false })
    }
}

// DIÁLOGO MODAL CON LAS IMÁGENES DE TABLAS DE VALORES NORMALES
@Composable
fun TablasReferenciaDialog(onDismiss: () -> Unit) {
    var tabSeleccionada by remember { mutableStateOf(0) }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Cerrar")
            }
        },
        title = {
            Text("Tablas de Valores Normales", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TabRow(selectedTabIndex = tabSeleccionada) {
                    Tab(selected = tabSeleccionada == 0, onClick = { tabSeleccionada = 0 }) {
                        Text("Azúcar", modifier = Modifier.padding(8.dp), fontSize = 12.sp)
                    }
                    Tab(selected = tabSeleccionada == 1, onClick = { tabSeleccionada = 1 }) {
                        Text("Oxígeno", modifier = Modifier.padding(8.dp), fontSize = 12.sp)
                    }
                    Tab(selected = tabSeleccionada == 2, onClick = { tabSeleccionada = 2 }) {
                        Text("Presión", modifier = Modifier.padding(8.dp), fontSize = 12.sp)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                val imgRes = when (tabSeleccionada) {
                    0 -> R.drawable.tabla_azucar
                    1 -> R.drawable.tabla_oxigeno
                    else -> R.drawable.tabla_presion
                }

                Image(
                    painter = painterResource(id = imgRes),
                    contentDescription = "Tabla de referencia",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                )
            }
        }
    )
}
