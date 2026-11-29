package com.example.lab14widgets

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

internal val amber = Color(0xFFF2CA87)
internal val deep = Color(0xFF172F38)
@Composable
internal fun LabTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = darkColorScheme(primary = amber, onPrimary = deep, background = deep,
        surface = Color(0xFF213D47), onSurface = Color(0xFFF1F6F7)), content = content)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LabTheme {
                Page("Laboratorio 14", "JETPACK GLANCE · WIDGETS") {
                    InfoCard("01 · Parte guiada", "Abre el widget guiado desde la pantalla de inicio. Sus botones llevan a dos actividades distintas.")
                    Button(onClick = { startActivity(Intent(this@MainActivity, WorkActivity::class.java)) }, modifier = Modifier.fillMaxWidth()) { Text("Abrir segunda vista") }
                    InfoCard("02 · Ejercicio final", "Widget de preparación ante emergencias. Accesos rápidos y progreso guardado de tu mochila.")
                    Button(onClick = { startActivity(Intent(this@MainActivity, PreparednessActivity::class.java)) }, modifier = Modifier.fillMaxWidth()) { Text("Abrir panel de preparación") }
                    InfoCard("Instalación del widget", "Mantén presionada la pantalla de inicio de Android, abre Widgets y busca Lab 14 Widgets. Arrastra ambos widgets al escritorio.")
                    Text("Proyecto académico independiente", style = MaterialTheme.typography.labelMedium, color = amber)
                }
            }
        }
    }
}

@Composable
internal fun Page(title: String, eyebrow: String, content: @Composable ColumnScope.() -> Unit) {
    Surface(modifier = Modifier.fillMaxSize(), color = deep) {
        Column(Modifier.fillMaxSize().safeDrawingPadding().verticalScroll(rememberScrollState()).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text(eyebrow, color = amber, style = MaterialTheme.typography.labelMedium)
            Text(title, style = MaterialTheme.typography.headlineLarge)
            content()
        }
    }
}

@Composable
internal fun InfoCard(title: String, body: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = amber)
            Text(body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun LabScreen(title: String, subtitle: String, back: (() -> Unit)? = null) {
    LabTheme {
        Page(title, "LABORATORIO 14 · PARTE GUIADA") {
            InfoCard("Navegación correcta", subtitle)
            if (back != null) Button(onClick = back) { Text("Volver") }
        }
    }
}
