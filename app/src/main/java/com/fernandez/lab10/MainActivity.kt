package com.fernandez.lab10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.fernandez.lab10.ui.theme.Lab10Theme
import com.fernandez.lab10.view.SeriesApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab10Theme {
                // Cargamos toda la aplicación (navegación + pantallas)
                SeriesApp()
            }
        }
    }
}
