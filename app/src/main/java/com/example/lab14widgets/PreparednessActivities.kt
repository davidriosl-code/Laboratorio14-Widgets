package com.example.lab14widgets

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class PreparednessActivity : ComponentActivity() {
    private var count by mutableIntStateOf(0)
    override fun onResume() { super.onResume(); count = ChecklistStore.count(this) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        count = ChecklistStore.count(this)
        setContent {
            LabTheme {
                Page("Tu preparación", "PREVENCIÓN · EJERCICIO FINAL") {
                    InfoCard("Mochila de emergencia", "$count de ${ChecklistStore.items.size} elementos marcados. ${ChecklistStore.percent(count)}% de la lista completada.")
                    LinearProgressIndicator(progress = { count.toFloat() / ChecklistStore.items.size }, modifier = Modifier.fillMaxWidth())
                    Button(onClick = { startActivity(Intent(this@PreparednessActivity, ChecklistActivity::class.java)) }, modifier = Modifier.fillMaxWidth()) { Text("Revisar mi mochila") }
                    OutlinedButton(onClick = { startActivity(Intent(this@PreparednessActivity, PreventionActivity::class.java)) }, modifier = Modifier.fillMaxWidth()) { Text("Consejos de prevención") }
                    Text("El progreso refleja elementos marcados, no una certificación de seguridad.", style = MaterialTheme.typography.bodySmall)
                    OutlinedButton(onClick = { startActivity(Intent(this@PreparednessActivity, MainActivity::class.java)) }) { Text("Inicio del laboratorio") }
                }
            }
        }
    }
}

class ChecklistActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LabTheme {
                var checked by remember { mutableStateOf(ChecklistStore.selected(this@ChecklistActivity)) }
                var status by remember { mutableStateOf("Los cambios se guardan en este dispositivo.") }
                fun persist(next: Set<String>) {
                    checked = next
                    ChecklistStore.save(this@ChecklistActivity, next)
                    status = "Guardado. Actualizando widgets…"
                    lifecycleScope.launch {
                        try { ChecklistStore.syncWidgets(applicationContext); status = "Guardado. Widget sincronizado." }
                        catch (e: kotlinx.coroutines.CancellationException) { throw e }
                        catch (e: Exception) { status = "Guardado. No se pudo actualizar el widget; vuelve a abrir esta pantalla." }
                    }
                }
                LaunchedEffect(Unit) {
                    try { ChecklistStore.syncWidgets(applicationContext) }
                    catch (e: kotlinx.coroutines.CancellationException) { throw e }
                    catch (e: Exception) { status = "Progreso guardado. Actualización del widget pendiente." }
                }
                Page("Mi mochila", "LISTA DE PREPARACIÓN") {
                    Text("${checked.size} / ${ChecklistStore.items.size} elementos", style = MaterialTheme.typography.titleLarge, color = amber)
                    LinearProgressIndicator(progress = { checked.size.toFloat() / ChecklistStore.items.size }, modifier = Modifier.fillMaxWidth())
                    for (item in ChecklistStore.items) {
                        Card(Modifier.fillMaxWidth()) {
                            Row(Modifier.fillMaxWidth().toggleable(value = item in checked, role = Role.Checkbox,
                                onValueChange = { value -> persist(if (value) checked + item else checked - item) }).padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked = item in checked, onCheckedChange = null)
                                Spacer(Modifier.width(12.dp)); Text(item)
                            }
                        }
                    }
                    Text(status, style = MaterialTheme.typography.bodySmall)
                    OutlinedButton(onClick = { persist(emptySet()) }, modifier = Modifier.fillMaxWidth()) { Text("Reiniciar lista") }
                    OutlinedButton(onClick = { finish() }) { Text("Volver") }
                }
            }
        }
    }
}

class PreventionActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LabTheme {
                Page("Consejos de prevención", "GUÍA BÁSICA · SIN CONEXIÓN") {
                    InfoCard("Plan familiar", "Acuerda un punto de encuentro y guarda los contactos importantes.")
                    InfoCard("Antes de una emergencia", "Identifica rutas de evacuación, revisa los suministros y mantén tus documentos accesibles.")
                    InfoCard("Información confiable", "Sigue las recomendaciones oficiales de las autoridades de tu localidad. Esta guía no reemplaza sus instrucciones.")
                    OutlinedButton(onClick = { finish() }) { Text("Volver") }
                }
            }
        }
    }
}
