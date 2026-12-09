package orrg.ies.proyecto_pm_gael

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import orrg.ies.proyecto_pm_gael.ui.theme.ProyectoPMGaelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProyectoPMGaelTheme {
                var pantallaActual by remember { mutableStateOf("inicio") }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color(0xFFF5F0E6) // Beis clarito
                ) { innerPadding ->
                    when (pantallaActual) {
                        "inicio" -> PantallaInicio(
                            modifier = Modifier.padding(innerPadding),
                            onIrALogin = { pantallaActual = "login" },
                            onIrARegistro = { pantallaActual = "registro" }
                        )
                        "login" -> PantallaLogin(
                            modifier = Modifier.padding(innerPadding),
                            onVolverInicio = { pantallaActual = "inicio" },
                            onIrARegistro = { pantallaActual = "registro" }
                        )
                        "registro" -> PantallaRegistro(
                            modifier = Modifier.padding(innerPadding),
                            onVolverInicio = { pantallaActual = "inicio" },
                            onIrALogin = { pantallaActual = "login" }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PantallaInicio(
    modifier: Modifier = Modifier,
    onIrALogin: () -> Unit,
    onIrARegistro: () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CabeceraVetStock(tamanoLogo = 290)

        Button(
            onClick = onIrALogin,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2E5A44)
            )
        ) {
            Text(
                text = "Iniciar Sesión",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Button(
            onClick = onIrARegistro,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4A7C63)
            )
        ) {
            Text(
                text = "Registrarse",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun PantallaLogin(
    modifier: Modifier = Modifier,
    onVolverInicio: () -> Unit,
    onIrARegistro: () -> Unit
) {
    var usuario by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onVolverInicio) {
                Text(
                    text = "Inicio de Sesión",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E5A44)
                )
            }
            TextButton(onClick = onIrARegistro) {
                Text(
                    text = "Registrarme",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF2E5A44)
                )
            }
        }

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CabeceraVetStock(tamanoLogo = 260)

            Row {
                TextField(
                    value = usuario,
                    onValueChange = { usuario = it },
                    label = { Text("Usuario") }
                )
            }
            Row {
                TextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña") },
                    visualTransformation = PasswordVisualTransformation()
                )
            }
        }
    }
}

@Composable
fun PantallaRegistro(
    modifier: Modifier = Modifier,
    onVolverInicio: () -> Unit,
    onIrALogin: () -> Unit
) {
    var usuario by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onVolverInicio) {
                Text(
                    text = "Registro",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2E5A44)
                )
            }
            TextButton(onClick = onIrALogin) {
                Text(
                    text = "Iniciar sesión",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF2E5A44)
                )
            }
        }

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CabeceraVetStock(tamanoLogo = 220)

            Row {
                TextField(
                    value = usuario,
                    onValueChange = { usuario = it },
                    label = { Text("Usuario") }
                )
            }
            Row {
                TextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Correo electrónico") }
                )
            }
            Row {
                TextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña") },
                    visualTransformation = PasswordVisualTransformation()
                )
            }
            Row {
                Button(
                    onClick = onIrALogin,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2E5A44)
                    )
                ) {
                    Text("Crear cuenta")
                }
            }
        }
    }
}

@Composable
fun CabeceraVetStock(tamanoLogo: Int = 270) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "VetStock",
            modifier = Modifier.offset(y = 18.dp),
            style = TextStyle(
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.ExtraBold,
                fontSize = 44.sp,
                letterSpacing = 2.sp,
                color = Color(0xFF2E5A44),
                shadow = Shadow(
                    color = Color(0x33000000),
                    offset = Offset(3f, 4f),
                    blurRadius = 6f
                )
            )
        )
        Image(
            painter = painterResource(id = R.drawable.logoapp),
            contentDescription = "Logo de la app",
            modifier = Modifier.size(tamanoLogo.dp),
            contentScale = ContentScale.Fit
        )
    }
}