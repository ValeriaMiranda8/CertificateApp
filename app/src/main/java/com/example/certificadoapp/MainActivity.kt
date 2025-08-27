package com.example.certificadoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CertificadoScreen()
        }
    }
}

@Composable
fun CertificadoScreen() {

    val nombreCompleto = "Karen VAleria Miranda Hernandez"
    val horasCurso = 120
    val nombreCurso = "Desarrollo de Apps con Kotlin"
    val empresa = "Tech Academy"
    val representante1 = "Ana García - Directora"
    val representante2 = "Carlos López - Instructor"

    // Diseño del certificado
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5DC)) // Color crema para fondo de certificado
    ) {
        // Fila con escudos y nombre de empresa (parte superior)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Escudo izquierdo temporal
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.Gray)
            ) {
                Text(
                    "Escudo",
                    color = Color.White,
                    fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Nombre de la empresa
            Text(
                text = empresa,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.width(16.dp))

            // Escudo derecho temporal
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color.DarkGray)
            ) {
                Text(
                    "Escudo",
                    color = Color.White,
                    fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }

        // Contenido principal del certificado (parte central)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Primer mensaje
            Text(
                text = "This certificate is presented to:",
                fontSize = 18.sp,
                color = Color.DarkGray,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Nombre completo (resaltado)
            Text(
                text = nombreCompleto,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF2C5530),
                modifier = Modifier.padding(bottom = 24.dp)
            )

            // Mensaje de horas completadas
            Text(
                text = "has completed a $horasCurso hours course on",
                fontSize = 16.sp,
                color = Color.DarkGray,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Nombre del curso
            Text(
                text = nombreCurso,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF8B4513),
                modifier = Modifier.padding(bottom = 40.dp)
            )

            // Firmas de los representantes
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                // Firma izquierda
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = representante1,
                        fontSize = 14.sp,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(40.dp))
                    Text(
                        text = "_________________________",
                        color = Color.Black
                    )
                }

                // Firma derecha
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = representante2,
                        fontSize = 14.sp,
                        color = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(40.dp))
                    Text(
                        text = "_________________________",
                        color = Color.Black
                    )
                }
            }
        }
    }
}