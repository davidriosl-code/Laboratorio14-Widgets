package com.example.lab14widgets

import android.content.Context
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.glance.appwidget.GlanceAppWidgetManager
import androidx.glance.appwidget.state.updateAppWidgetState
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

internal object ChecklistStore {
    val items = listOf("Agua potable", "Alimentos no perecibles", "Linterna y pilas", "Botiquín", "Documentos y contactos", "Radio portátil")
    val widgetCount = intPreferencesKey("completed_count")
    private val mutex = Mutex()
    private fun prefs(context: Context) = context.getSharedPreferences("lab14_checklist", Context.MODE_PRIVATE)
    fun selected(context: Context): Set<String> = prefs(context).getStringSet("selected", emptySet()).orEmpty().intersect(items.toSet())
    fun save(context: Context, selected: Set<String>) {
        prefs(context).edit().putStringSet("selected", selected.intersect(items.toSet())).apply()
    }
    fun count(context: Context) = selected(context).size
    fun percent(count: Int): Int = count.coerceIn(0, items.size) * 100 / items.size
    suspend fun syncWidgets(context: Context) = mutex.withLock {
        val widget = PreparednessWidget()
        for (id in GlanceAppWidgetManager(context).getGlanceIds(PreparednessWidget::class.java)) {
            updateAppWidgetState(context, id) { it[widgetCount] = count(context) }
            widget.update(context, id)
        }
    }
}
