package com.example.certificateapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable   // <--- ESTE
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.certificateapp.ui.theme.CertificateAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CertificateAppTheme {
                // Variables del certificado
                val studentName = "Karen Valeria Miranda Hernandez"
                val hours = 60
                val course = "Temas Selectos de Programacion"

                CertificateScreen(studentName, hours, course)
            }
        }
    }
}@Composable
fun CertificateScreen(studentName: String, hours: Int, course: String) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFEFEF)) // color de fondo
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            // --- Primer renglón: Escudos y empresa ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.tt),
                    contentDescription = "Escudo izquierdo",
                    modifier = Modifier.size(50.dp)
                )

                Text(
                    text = "Facultad de Ingenieria",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Image(
                    painter = painterResource(id = R.drawable.ggg),
                    contentDescription = "Escudo derecho",
                    modifier = Modifier.size(50.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- Segundo renglón ---
            Text(text = "Se otorga el certificado a:", fontSize = 16.sp)

            Spacer(modifier = Modifier.height(16.dp))

            // --- Tercer renglón: Nombre ---
            Text(
                text = studentName,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- Cuarto renglón ---
            Text(text = "Completo las $hours horas del curso en: ", fontSize = 16.sp)

            Spacer(modifier = Modifier.height(8.dp))

            // --- Quinto renglón: Curso ---
            Text(
                text = course,
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(32.dp))

            // --- Sexto renglón: Firmas ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Roberto Flores", fontWeight = FontWeight.Bold)
                    Text("Director")
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("julieta Lemus", fontWeight = FontWeight.Bold)
                    Text("Coordinadora")
                }
            }
        }
    }
}

