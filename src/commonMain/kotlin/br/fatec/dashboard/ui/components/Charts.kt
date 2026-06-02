package br.fatec.dashboard.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.fatec.dashboard.ui.theme.UpBarberBorder
import br.fatec.dashboard.ui.theme.UpBarberSurface
import br.fatec.dashboard.ui.theme.UpBarberYellow

/**
 * Módulo nativo KMP para Gráficos. Usando Canvas do Compose Multiplatform garante
 * que o gráfico renderize de forma 100% idêntica e perfomática no Web Wasm, Android e iOS,
 * sem depender de bibliotecas externas pesadas.
 */

@Composable
fun KmpPieChart(
    data: Map<String, Double>, 
    colors: List<Color> = listOf(UpBarberYellow, UpBarberBorder, Color.Gray),
    modifier: Modifier = Modifier
) {
    if (data.isEmpty()) return
    val total = data.values.sum()
    if (total == 0.0) return

    Box(contentAlignment = Alignment.Center, modifier = modifier.size(200.dp)) {
        Canvas(modifier = Modifier.size(160.dp)) {
            var startAngle = -90f
            data.entries.forEachIndexed { index, entry ->
                val sweepAngle = (entry.value / total) * 360f
                drawArc(
                    color = colors.getOrElse(index) { Color.White },
                    startAngle = startAngle,
                    sweepAngle = sweepAngle.toFloat(),
                    useCenter = false,
                    style = Stroke(width = 40f)
                )
                startAngle += sweepAngle.toFloat()
            }
        }
        // Centro (Porcentagem do principal item)
        val firstEntry = data.entries.firstOrNull()
        if (firstEntry != null) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                val percentage = ((firstEntry.value / total) * 100).toInt()
                Text("$percentage%", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text(firstEntry.key, color = Color.Gray, fontSize = 10.sp)
            }
        }
    }
}

@Composable
fun KmpBarChart(
    data: Map<String, Double>,
    modifier: Modifier = Modifier
) {
    val maxVal = data.values.maxOrNull() ?: 1.0
    
    Row(
        modifier = modifier.fillMaxWidth().height(200.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.Bottom
    ) {
        data.forEach { (label, value) ->
            val heightRatio = (value / maxVal).toFloat()
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
                modifier = Modifier.fillMaxHeight()
            ) {
                Box(
                    modifier = Modifier
                        .width(40.dp)
                        .fillMaxHeight(heightRatio)
                        .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                        .background(UpBarberYellow.copy(alpha = 0.8f))
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(label, color = Color.Gray, fontSize = 10.sp)
            }
        }
    }
}
