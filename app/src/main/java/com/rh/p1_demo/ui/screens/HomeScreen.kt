package com.rh.p1_demo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rh.p1_demo.logic.PrimeCalculator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun ThreadDemoScreen() {
    // 'remember' guarda el estado de la variable para que no se borre al girar la pantalla
    // 'mutableStateOf' hace que, si el texto cambia, la pantalla se actualice sola
    var resultText by remember { mutableStateOf("Elegir Tipo de Ejecución") }
    var timerValue by remember { mutableStateOf(0L) } // Guradar los milisegundos
    var isTimerRunning by remember { mutableStateOf(false) } // Estado inicial apagadao
    val scope = rememberCoroutineScope()

    // Este bloque de código "escucha" si isTimerRunning cambia a true
    // Si es true, empieza a sumar tiempo cada 10 milisegundos
    LaunchedEffect(isTimerRunning) {
        if (isTimerRunning) {
            val startTime = System.currentTimeMillis()
            while (isTimerRunning) {
                timerValue = System.currentTimeMillis() - startTime
                kotlinx.coroutines.delay(10) // Pequeña pausa para no saturar
            }
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Tiempo de ejecución: ${timerValue / 1000.0} [s]",
            style = MaterialTheme.typography.displayMedium,
            color = if (isTimerRunning) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
        )

        // RESULTADOS
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = resultText, style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(20.dp))

        // BOTÓN 1: MODO SECUENCIAL (EL MALO)
        Button(
            onClick = {
                timerValue = 0L
                isTimerRunning = true // Intentamos arrancar el timer
                resultText = "Calculando secuencial..."

                // AQUÍ ESTÁ EL TRUCO: Al llamar a esto en el hilo principal,
                // el 'LaunchedEffect' de arriba nunca llega a ejecutarse
                // porque este hilo está ocupado aquí abajo:
                val res = PrimeCalculator.findNthPrime(500000)

                isTimerRunning = false // Detenemos
                resultText = "Terminado: $res"
            },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Secuencial (El Timer se congela)")
        }

        Spacer(modifier = Modifier.height(10.dp))

        // BOTÓN 2: MODO HILOS (EL BUENO)
        Button(
            onClick = {
                timerValue = 0L
                isTimerRunning = true
                resultText = "Calculando con hilos..."

                scope.launch {
                    // Enviamos el cálculo a otro hilo (Default)
                    val res = withContext(Dispatchers.Default) {
                        PrimeCalculator.findNthPrime(500000)
                    }

                    // Cuando termina, volvemos al Main para avisar
                    isTimerRunning = false
                    resultText = "Terminado en hilo: $res"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Multihilo (El Timer avanza)")
        }
    }
}