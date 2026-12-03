package com.atom.myapp.views

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.atom.myapp.data.RegistroSalud
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

fun calcularPromedios(lista: List<RegistroSalud>): Triple<Double, Double, Double> {
    if (lista.isEmpty()) return Triple(0.0, 0.0, 0.0)
    val promPresion = lista.map { it.presion }.average()
    val promOxigeno = lista.map { it.oxigeno }.average()
    val promAzucar = lista.map { it.azucar }.average()
    return Triple(promPresion, promOxigeno, promAzucar)
}

// 1. SPLASH SCREEN
@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    var startAnimation by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (startAnimation) 1.2f else 0.5f,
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
        delay(2000)
        onTimeout()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D47A1)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .scale(scale)
                .alpha(alpha)
        ) {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = "Logo Salud",
                tint = Color.Red,
                modifier = Modifier.size(100.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "App Salud",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Monitoreo de Signos Vitales",
                fontSize = 16.sp,
                color = Color(0xFFBBDEFB)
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
        "Bienvenido a App Salud",
        "Registro de Signos Vitales",
        "Monitoreo Continuo"
    )
    val descripciones = listOf(
        "Controla tu salud de forma fácil, rápida y segura desde tu celular.",
        "Registra tu Presión Arterial, Oxígeno en Sangre (%) y Azúcar.",
        "Visualiza promedios al instante y consulta tu historial cuando lo necesites."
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
                text = "DASHBOARD",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0D47A1)
            )

            DashboardCard(
                titulo = "Promedio Azúcar",
                valor = "%.1f mg/dL".format(promAzucar),
                colorFondo = Color(0xFFE3F2FD),
                colorTexto = Color(0xFF0D47A1),
                icono = Icons.Default.FavoriteBorder
            )

            DashboardCard(
                titulo = "Promedio de Presión",
                valor = "%.1f mmHg".format(promPresion),
                colorFondo = Color(0xFFE8F5E9),
                colorTexto = Color(0xFF1B5E20),
                icono = Icons.Default.Favorite
            )

            DashboardCard(
                titulo = "Oxígeno en Sangre (%)",
                valor = "%.1f %%".format(promOxigeno),
                colorFondo = Color(0xFFFFF3E0),
                colorTexto = Color(0xFFE65100),
                icono = Icons.Default.Refresh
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

// 4. ALL (HISTORIAL DE REGISTROS)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialScreen(
    lista: List<RegistroSalud>,
    onAgregarClick: () -> Unit,
    onEditarClick: (RegistroSalud) -> Unit,
    onEliminarClick: (String) -> Unit,
    onVolverHome: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ALL / HISTORIAL", fontWeight = FontWeight.Bold) },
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
                items(lista, key = { it.id }) { registro ->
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
                            onClick = { onEditarClick(registro) },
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
                                    Text(text = "Editar >", fontSize = 12.sp, color = Color(0xFF1976D2), fontWeight = FontWeight.Bold)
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

// 5. ADD (AGREGAR REGISTRO)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgregarScreen(
    onGuardarClick: (Double, Double, Double) -> Unit,
    onVolverClick: () -> Unit
) {
    var presionInput by remember { mutableStateOf("") }
    var oxigenoInput by remember { mutableStateOf("") }
    var azucarInput by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("ADD / AGREGAR", fontWeight = FontWeight.Bold) },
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = presionInput,
                onValueChange = { presionInput = it },
                label = { Text("PRESIÓN (mmHg)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = oxigenoInput,
                onValueChange = { oxigenoInput = it },
                label = { Text("OXÍGENO (%)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = azucarInput,
                onValueChange = { azucarInput = it },
                label = { Text("AZÚCAR (mg/dL)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val p = presionInput.toDoubleOrNull() ?: 120.0
                    val o = oxigenoInput.toDoubleOrNull() ?: 98.0
                    val a = azucarInput.toDoubleOrNull() ?: 95.0
                    onGuardarClick(p, o, a)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2))
            ) {
                Text("GUARDAR", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
            }
        }
    }
}

// 6. EDIT (EDITAR REGISTRO)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarScreen(
    registro: RegistroSalud,
    onGuardarClick: (RegistroSalud) -> Unit,
    onVolverClick: () -> Unit
) {
    var presionInput by remember { mutableStateOf(registro.presion.toString()) }
    var oxigenoInput by remember { mutableStateOf(registro.oxigeno.toString()) }
    var azucarInput by remember { mutableStateOf(registro.azucar.toString()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("EDIT / EDITAR", fontWeight = FontWeight.Bold) },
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = presionInput,
                onValueChange = { presionInput = it },
                label = { Text("PRESIÓN (mmHg)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = oxigenoInput,
                onValueChange = { oxigenoInput = it },
                label = { Text("OXÍGENO (%)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = azucarInput,
                onValueChange = { azucarInput = it },
                label = { Text("AZÚCAR (mg/dL)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val p = presionInput.toDoubleOrNull() ?: registro.presion
                    val o = oxigenoInput.toDoubleOrNull() ?: registro.oxigeno
                    val a = azucarInput.toDoubleOrNull() ?: registro.azucar
                    onGuardarClick(registro.copy(presion = p, oxigeno = o, azucar = a))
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
}
