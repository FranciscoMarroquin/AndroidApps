package com.atom.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.atom.myapp.ui.theme.MyAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BlogSantosLaguna(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BlogSantosLaguna(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        
        // --- SECCIÓN: ENCABEZADO ---
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(id = R.drawable.santos2),
                    contentDescription = "Logo Santos",
                    modifier = Modifier.size(50.dp)
                )
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Text(
                    text = "Santos Laguna",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF005826)
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }

        // --- SECCIÓN: ÚLTIMA VICTORIA ---
        item {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Volvioooo a ganar el santos!",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(12.dp))
                
                AsyncImage(
                    model = "https://i.postimg.cc/FHHYnKdb/Bullaude.jpg",
                    contentDescription = "Foto de la victoria",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Es notorio el cambio de actitud y en el juego, sin embargo los resultados" +
                            " no acompañaban esa mejora, de pelear los partidos con Tigres, Monterrey, America y Cruz Azul," +
                            ", el resultado con Juarez no era negociable, y en el partido asi " +
                            "se vio con un dominio total de los guerreros, marcador 2-1 en el clasico Maquilero",
                    fontSize = 16.sp,
                    color = Color.DarkGray
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
        }

        // --- SECCIÓN: PRÓXIMO PARTIDO ---
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE8F5E9), RoundedCornerShape(12.dp))
                    .padding(16.dp)
            ) {
                Text(
                    text = "Próximo Partido",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF005826)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Santos vs Toluca", fontSize = 18.sp, fontWeight = FontWeight.Medium)
                    Text(text = "Domingo, 6:00 PM", fontSize = 16.sp, color = Color.Gray)
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
        }


        item {
            Text(
                text = "Galería Gerrera Semanal",
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(12.dp))
            
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                val imagenes = listOf(
                    "https://i.postimg.cc/VkhXqtG4/5.jpg",
                    "https://i.postimg.cc/T2nQTt7R/2.jpg",
                    "https://i.postimg.cc/HntQXPR4/3.jpg",
                    "https://i.postimg.cc/Dy2Qnn4S/4.jpg",
                )
                
                items(imagenes.size) { index ->
                    AsyncImage(
                        model = imagenes[index],
                        contentDescription = "Galería $index",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(150.dp)
                            .clip(RoundedCornerShape(8.dp))
                    )
                }
            }
            

            Spacer(modifier = Modifier.height(32.dp))
        }

        item {
            Text(
                text = "El Clasico del cielo \uD83D\uDC7C\uD83C\uDFFB \uD83C\uDD9A \uD83D\uDC79 ",
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = """
                    El Toluca es candidato al campeonato y Santos busca el milagro para entrar en la liguilla.
                    
                    Sumando que Santos viene de ganarle solamente 2 veces al toluca en los ultimos 4 años, 3-1 el 5 de Noviembre del 2023 y 2-0 del 24 de Septiembre del 2024.
                """.trimIndent(),
                fontSize = 19.sp,
                color = Color.DarkGray
            )


            Spacer(modifier = Modifier.height(24.dp))

            AsyncImage(
                model = "https://i.postimg.cc/3x0Fb9v3/8.webp",
                contentDescription = "Estadio del toluca",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(18.dp))
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun BlogSantosLagunaPreview() {
    MyAppTheme {
        BlogSantosLaguna()
    }
}