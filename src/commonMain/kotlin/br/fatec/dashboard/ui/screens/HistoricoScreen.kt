package br.fatec.dashboard.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.fatec.dashboard.models.Servico
import br.fatec.dashboard.ui.theme.UpBarberBorder
import br.fatec.dashboard.ui.theme.UpBarberSurface
import br.fatec.dashboard.ui.theme.UpBarberTextSecondary
import br.fatec.dashboard.ui.theme.UpBarberYellow
import br.fatec.dashboard.viewmodels.HistoricoViewModel

@Composable
fun HistoricoScreen(viewModel: HistoricoViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(40.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
            Column {
                Text("Histórico de Serviços", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text("Registro completo de transações e serviços realizados.", color = Color.Gray, fontSize = 16.sp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedButton(
                    onClick = { /* Filtrar */ },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Icon(Icons.Default.FilterList, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("FILTRAR", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = { /* Exportar */ },
                    colors = ButtonDefaults.buttonColors(containerColor = UpBarberYellow, contentColor = Color(0xFF3A3000)),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Icon(Icons.Default.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("EXPORTAR", fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (uiState.isLoading) {
            CircularProgressIndicator(color = UpBarberYellow)
            return
        }

        if (uiState.error != null) {
            Text(uiState.error ?: "Erro ao carregar", color = Color.Red)
            return
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(UpBarberSurface)
                .padding(bottom = 16.dp)
        ) {
            // Cabeçalho da tabela
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF201F1F))
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("DATA", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("CLIENTE", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1.5f))
                Text("SERVIÇO", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1.5f))
                Text("MÉTODO", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("VALOR", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f), textAlign = TextAlign.End)
                Text("STATUS", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f), textAlign = TextAlign.Center)
                Text("AÇÃO", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.width(60.dp), textAlign = TextAlign.Center)
            }

            Divider(color = UpBarberBorder)

            LazyColumn {
                items(uiState.servicos) { servico ->
                    ServicoRow(servico, onDelete = { viewModel.deletarServico(servico.id) })
                    Divider(color = UpBarberBorder)
                }
                
                if (uiState.servicos.isEmpty()) {
                    item {
                        Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text("Nenhum histórico encontrado.", color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ServicoRow(servico: Servico, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Data
        Text(servico.dataServico, color = Color.White, fontSize = 14.sp, modifier = Modifier.weight(1f))

        // Cliente
        Row(modifier = Modifier.weight(1.5f), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(32.dp).clip(CircleShape).background(Color(0xFF2A2A2A)), contentAlignment = Alignment.Center) {
                Text(servico.nomeCliente.take(2).uppercase(), color = UpBarberYellow, fontWeight = FontWeight.Bold, fontSize = 12.sp)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(servico.nomeCliente, color = Color.White, fontWeight = FontWeight.Medium, fontSize = 14.sp)
        }

        // Serviço e Barbeiro
        Column(modifier = Modifier.weight(1.5f)) {
            Text(servico.servico, color = Color.White, fontSize = 14.sp)
            Text(servico.nomeBarbeiro, color = Color.Gray, fontSize = 12.sp)
        }

        // Metodo
        Text(servico.metodoPagamento, color = Color.White, fontSize = 14.sp, modifier = Modifier.weight(1f))

        // Valor
        Text("R$ ${servico.valor}", color = UpBarberYellow, fontSize = 16.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f), textAlign = TextAlign.End)

        // Status
        Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
            val (statusColor, bgColor) = when (servico.statusPagamento.uppercase()) {
                "PAGO" -> Color(0xFF34D399) to Color(0xFF064E3B)
                "CANCELADO" -> Color(0xFFF87171) to Color(0xFF7F1D1D)
                else -> Color(0xFFFBBF24) to Color(0xFF78350F)
            }
            
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(bgColor)
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(servico.statusPagamento.uppercase(), color = statusColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Ações
        Box(modifier = Modifier.width(60.dp), contentAlignment = Alignment.Center) {
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Deletar", tint = Color.Red)
            }
        }
    }
}
