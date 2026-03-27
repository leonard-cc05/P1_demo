package com.rh.p1_demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.rh.p1_demo.ui.screens.ThreadDemoScreen
import com.rh.p1_demo.ui.theme.P1_demoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P1_demoTheme {
                Surface(modifier = Modifier.fillMaxSize()) { // El fondo de la pantalla
                    ThreadDemoScreen() // Llamamos a nuestra pantalla personalizada
                }
            }
        }
    }
}

