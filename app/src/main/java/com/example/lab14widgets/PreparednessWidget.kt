package com.example.lab14widgets

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.*
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.SizeMode
import androidx.glance.appwidget.provideContent
import androidx.glance.appwidget.LinearProgressIndicator
import androidx.glance.layout.*
import androidx.glance.state.PreferencesGlanceStateDefinition
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.datastore.preferences.core.Preferences

class PreparednessWidget : GlanceAppWidget() {
    override val sizeMode = SizeMode.Exact
    override val stateDefinition = PreferencesGlanceStateDefinition

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val initial = ChecklistStore.count(context)
        provideContent {
            GlanceTheme {
                val count = (currentState<Preferences>()[ChecklistStore.widgetCount] ?: initial)
                    .coerceIn(0, ChecklistStore.items.size)
                Content(count)
            }
        }
    }

    @Composable
    private fun Content(count: Int) {
        val compact = LocalSize.current.width < 250.dp
        val tall = LocalSize.current.height >= 170.dp
        val amber = ColorProvider(Color(0xFFF2CA87))
        val light = ColorProvider(Color(0xFFF1F6F7))
        val muted = ColorProvider(Color(0xFFB6CDD1))
        val colors = ButtonDefaults.buttonColors(backgroundColor = amber, contentColor = ColorProvider(Color(0xFF172F38)))
        Column(
            modifier = GlanceModifier.fillMaxSize().background(Color(0xFF172F38)).padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("PREPARACIÓN", style = TextStyle(color = amber, fontSize = 11.sp, fontWeight = FontWeight.Bold))
            Text("Mochila: $count/${ChecklistStore.items.size}", style = TextStyle(color = light, fontSize = 20.sp, fontWeight = FontWeight.Bold), maxLines = 1)
            if (tall) Text("${ChecklistStore.percent(count)}% de la lista completada", style = TextStyle(color = muted, fontSize = 12.sp), maxLines = 1)
            Spacer(GlanceModifier.height(5.dp))
            LinearProgressIndicator(progress = count.toFloat() / ChecklistStore.items.size,
                modifier = GlanceModifier.fillMaxWidth().height(5.dp), color = amber,
                backgroundColor = ColorProvider(Color(0xFF44606A)))
            Spacer(GlanceModifier.height(8.dp))
            Row(modifier = GlanceModifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Button("Mochila", onClick = actionStartActivity<ChecklistActivity>(), colors = colors,
                    modifier = GlanceModifier.defaultWeight())
                if (!compact) {
                    Spacer(GlanceModifier.width(6.dp))
                    Button("Consejos", onClick = actionStartActivity<PreventionActivity>(), colors = colors,
                        modifier = GlanceModifier.defaultWeight())
                }
            }
            if (tall) {
                Spacer(GlanceModifier.height(4.dp))
                Text("Abrir panel", modifier = GlanceModifier.clickable(actionStartActivity<PreparednessActivity>()).padding(4.dp),
                    style = TextStyle(color = light, fontSize = 12.sp))
            }
        }
    }
}
