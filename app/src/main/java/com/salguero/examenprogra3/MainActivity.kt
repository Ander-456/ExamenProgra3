package com.salguero.examenprogra3

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.salguero.examenprogra3.ui.theme.ExamenProgra3Theme

// MODELO DE DATOS
data class Habitacion(
    val titulo: String,
    val ciudad: String,
    val precio: String,
    val descripcion: String,
    val imagenRes: Int
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // LISTA DE HABITACIONES
        val listaDeHabitaciones = listOf(
            Habitacion("Calle Sparta,\nManizales", "Manizales", "$ 200", "Barrio la Ceremonia, 3er piso + terraza", R.drawable.habitacion_hotel),
            Habitacion("Av. Santander,\nMedellín", "Medellín", "$ 150", "Aparta estudio céntrico, 2do piso", R.drawable.habitacion_medellin),
            Habitacion("Zona T,\nBogotá", "Bogotá", "$ 350", "Penthouse con vista a la ciudad", R.drawable.zonatbogota),
            Habitacion("Playa Blanca,\nCartagena", "Cartagena", "$ 500", "Casa frente al mar, piscina incluida", R.drawable.playablanca)
        )

        setContent {
            ExamenProgra3Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaListaHabitaciones(listaDeHabitaciones)
                }
            }
        }
    }
}

// Dibuja la lista usando LazyColumn
@Composable
fun PantallaListaHabitaciones(habitaciones: List<Habitacion>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA)),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        items(habitaciones) { habitacion ->
            TarjetaHabitacion(habitacion)
        }
    }
}

@Composable
fun TarjetaHabitacion(habitacion: Habitacion) {
    val context = LocalContext.current // Captura el contexto necesario para abrir WhatsApp

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable {  },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {

            Text(
                text = "Alquileres",
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF00897B))
                    .padding(8.dp),
                color = Color.White,
                fontSize = 12.sp
            )

            Image(
                painter = painterResource(id = habitacion.imagenRes),
                contentDescription = "Foto del hotel",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(16.dp)) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = habitacion.titulo,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Icono Ubicación",
                            modifier = Modifier.size(16.dp),
                            tint = Color.Gray
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = habitacion.ciudad, fontSize = 12.sp, color = Color.Gray)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = habitacion.precio,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = habitacion.descripcion,
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(16.dp))

                TextButton(
                    onClick = {
                        // Construye el mensaje y abre WhatsApp
                        val mensaje = "Hola, estoy interesado en alquilar la opción: ${habitacion.titulo.replace("\n", " ")}"
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://wa.me/50246151012?text=${Uri.encode(mensaje)}")
                        )
                        context.startActivity(intent)
                    },
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.padding(bottom = 8.dp)
                ) {
                    Text(
                        text = "CONTACTAR",
                        color = Color(0xFF1976D2),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
            }
        }
    }
}