package com.example.appciclo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text

import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.appciclo.ui.theme.APPCicloTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    private val TAG = "CicloVida"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        android.util.Log.d(TAG, "onCreate: Activity creada")
        enableEdgeToEdge()
        setContent {

            setContent {
                APPCicloTheme {
                    RegistroIncidenciasScreen()
                }
            }




        }
    }
    override fun onStart() {
        super.onStart()
        android.util.Log.d(TAG, "onStart: Activity visible")
    }

    override fun onResume() {
        super.onResume()
        android.util.Log.d(TAG, "onResume: Activity en primer plano")
    }

    override fun onPause() {
        super.onPause()
        android.util.Log.d(TAG, "onPause: Activity pierde primer plano")
    }

    override fun onStop() {
        super.onStop()
        android.util.Log.d(TAG, "onStop: Activity no visible")
    }

    override fun onDestroy() {
        super.onDestroy()
        android.util.Log.d(TAG, "onDestroy: Activity destruida")
    }
}



@Composable
fun RegistroIncidenciasScreen(
    vm: IncidenciaViewModel = viewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Registro de incidencias")

        OutlinedTextField(
            value = vm.titulo,
            onValueChange = vm::actualizarTitulo,
            label = { Text("Título de incidencia") }
        )

        Text("Selecciona la prioridad")

        Row {
            Button(onClick = {
                vm.actualizarPrioridad("Alta")
            }) {
                Text("Alta")
            }

            Button(onClick = {
                vm.actualizarPrioridad("Media")
            }) {
                Text("Media")
            }

            Button(onClick = {
                vm.actualizarPrioridad("Baja")
            }) {
                Text("Baja")
            }
        }

        Text("Título: ${vm.titulo}")
        Text("Prioridad: ${vm.prioridad}")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    APPCicloTheme {
        RegistroIncidenciasScreen()
        GreetingPreview()
    }
}