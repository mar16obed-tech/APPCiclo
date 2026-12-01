
package com.example.appciclo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appciclo.ui.theme.APPCicloTheme

class MainActivity : ComponentActivity() {

    private val TAG = "CicloVida"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        android.util.Log.d(TAG, "onCreate: Activity creada")

        enableEdgeToEdge()

        setContent {
            APPCicloTheme {
                RegistroIncidenciasScreen()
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
    val incidencias by vm.incidencias.collectAsState(initial = emptyList())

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
            label = { Text("Título de incidencia") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = vm.descripcion,
            onValueChange = vm::actualizarDescripcion,
            label = { Text("Descripción de incidencia") },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Selecciona la prioridad")

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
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

        Button(
            onClick = {
                vm.guardarIncidencia()
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = vm.titulo.isNotBlank() && vm.descripcion.isNotBlank()
        ) {
            Text("Guardar incidencia")
        }

        Divider()

        Text("Incidencias registradas")

        incidencias.forEach { incidencia ->
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp)
                ) {
                    Text("Título: ${incidencia.titulo}")
                    Text("Descripción: ${incidencia.descripcion}")
                    Text("Prioridad: ${incidencia.prioridad}")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    APPCicloTheme {
        RegistroIncidenciasScreen()
    }
}
