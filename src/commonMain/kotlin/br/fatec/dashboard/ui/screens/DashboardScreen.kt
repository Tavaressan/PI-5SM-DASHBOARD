package br.fatec.dashboard.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.fatec.dashboard.ui.components.KmpBarChart
import br.fatec.dashboard.ui.components.KmpPieChart
import br.fatec.dashboard.ui.theme.UpBarberSurface
import br.fatec.dashboard.ui.theme.UpBarberYellow
import br.fatec.dashboard.viewmodels.DashboardViewModel

@Composable
fun DashboardScreen(viewModel: DashboardViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(40.dp)) {
        Text("Painel de Controle", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Text("Visão geral do desempenho da barbearia hoje.", color = Color.Gray, fontSize = 16.sp)

        Spacer(modifier = Modifier.height(32.dp))

        if (uiState.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = UpBarberYellow)
            }
            return
        }

        if (uiState.error != null) {
            Box(Modifier.fillMaxSize().background(Color.Red.copy(alpha = 0.1f)).padding(16.dp)) {
                Text(uiState.error ?: "Erro", color = Color.Red)
            }
            return
        }

        // Metrics Row
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            MetricCard("Faturamento do Dia", "R$ ${uiState.faturamentoDia}", modifier = Modifier.weight(1f), highlight = true)
            MetricCard("Cortes Realizados", "${uiState.quantidadeCortes}", modifier = Modifier.weight(1f))
            
            val ticketMedio = if (uiState.quantidadeCortes > 0) uiState.faturamentoMes / uiState.quantidadeCortes else 0.0
            MetricCard("Ticket Médio", "R$ ${ticketMedio.toInt()}", modifier = Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Gráficos Bento Grid
        Row(modifier = Modifier.fillMaxWidth().height(350.dp), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            // Faturamento Semanal (Simulado a partir dos dados mensais ou reais)
            Box(modifier = Modifier.weight(2f).fillMaxHeight().clip(RoundedCornerShape(8.dp)).background(UpBarberSurface).padding(24.dp)) {
                Column(Modifier.fillMaxSize()) {
                    Text("Faturamento Semanal", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    // Mock data para Bar Chart de dias da semana
                    val fakeWeekData = mapOf(
                        "Seg" to 850.0, "Ter" to 1200.0, "Qua" to 1050.0, 
                        "Qui" to 1500.0, "Sex" to 1850.0, "Sab" to (uiState.faturamentoDia.takeIf { it > 0 } ?: 2100.0)
                    )
                    KmpBarChart(data = fakeWeekData, modifier = Modifier.fillMaxSize())
                }
            }

            // Gráfico Pagamentos
            Box(modifier = Modifier.weight(1f).fillMaxHeight().clip(RoundedCornerShape(8.dp)).background(UpBarberSurface).padding(24.dp)) {
                Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Meios de Pagamento", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.Start))
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    val mapGrafico = uiState.faturamentoPorMetodoPagamento.ifEmpty {
                        mapOf("PIX" to 65.0, "CARTÃO" to 35.0) // Mock se vazio
                    }
                    KmpPieChart(data = mapGrafico)
                }
            }
        }
    }
}

@Composable
fun MetricCard(title: String, value: String, modifier: Modifier = Modifier, highlight: Boolean = false) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(UpBarberSurface)
            .then(if (highlight) Modifier.background(UpBarberYellow.copy(alpha = 0.1f)) else Modifier)
            .padding(24.dp)
    ) {
        Column {
            Text(title.uppercase(), color = Color.Gray, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Text(value, color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }
    }
}
