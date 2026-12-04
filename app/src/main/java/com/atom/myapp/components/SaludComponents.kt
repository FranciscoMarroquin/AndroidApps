package com.atom.myapp.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
            Text("Valores Normales de Referencia", fontWeight = FontWeight.Bold, fontSize = 18.sp)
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

                when (tabSeleccionada) {
                    0 -> TablaAzucarCompose()
                    1 -> TablaOxígenoCompose()
                    else -> TablaPresiónCompose()
                }
            }
        }
    )
}

@Composable
fun TablaAzucarCompose() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Objetivos de Glucosa (Azúcar)", fontWeight = FontWeight.Bold, color = Color(0xFF004D40), fontSize = 14.sp)

        TablaRowHeader("Condición", "Al Despertar", "2h Post-Comida")
        TablaRowItem("No Diabético", "80 - 99 mg/dL", "80 - 140 mg/dL", Color(0xFFE8F5E9), Color(0xFF1B5E20))
        TablaRowItem("Diabetes Tipo 2", "80 - 130 mg/dL", "80 - 180 mg/dL", Color(0xFFFFF3E0), Color(0xFFE65100))
        TablaRowItem("Diabetes Tipo 1", "80 - 130 mg/dL", "80 - 180 mg/dL", Color(0xFFFFEBEE), Color(0xFFC62828))
    }
}

@Composable
fun TablaOxígenoCompose() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Niveles de Oxígeno en Sangre (% SpO2)", fontWeight = FontWeight.Bold, color = Color(0xFF0D47A1), fontSize = 14.sp)

        TablaRowItem("NORMAL", "95% - 100%", "Saludable", Color(0xFFE8F5E9), Color(0xFF1B5E20))
        TablaRowItem("ELEVADO / BAJO", "91% - 94%", "Atención necesaria", Color(0xFFFFF3E0), Color(0xFFE65100))
        TablaRowItem("PELIGRO", "≤ 90%", "Atención médica urgente", Color(0xFFFFEBEE), Color(0xFFC62828))
    }
}

@Composable
fun TablaPresiónCompose() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Categorías de Presión Arterial (AHA)", fontWeight = FontWeight.Bold, color = Color(0xFFB71C1C), fontSize = 14.sp)

        TablaRowItem("NORMAL", "Sistólica < 120", "Diastólica < 80", Color(0xFFE8F5E9), Color(0xFF1B5E20))
        TablaRowItem("ELEVADA", "120 - 129", "Diastólica < 80", Color(0xFFFFF8E1), Color(0xFFF57F17))
        TablaRowItem("HIPERTENSIÓN E1", "130 - 139", "80 - 89 mmHg", Color(0xFFFFF3E0), Color(0xFFE65100))
        TablaRowItem("HIPERTENSIÓN E2", "≥ 140 mmHg", "≥ 90 mmHg", Color(0xFFFFEBEE), Color(0xFFC62828))
    }
}

@Composable
fun TablaRowHeader(col1: String, col2: String, col3: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0D47A1)),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(10.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(col1, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 12.sp)
            Text(col2, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 12.sp)
            Text(col3, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 12.sp)
        }
    }
}

@Composable
fun TablaRowItem(col1: String, col2: String, col3: String, bg: Color, textCol: Color) {
    Card(
        colors = CardDefaults.cardColors(containerColor = bg),
        shape = RoundedCornerShape(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(col1, fontWeight = FontWeight.Bold, color = textCol, fontSize = 12.sp, modifier = Modifier.weight(1f))
            Text(col2, color = textCol, fontSize = 12.sp, modifier = Modifier.weight(1f))
            Text(col3, color = textCol, fontSize = 12.sp, modifier = Modifier.weight(1f))
        }
    }
}
