package br.fatec.dashboard.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.fatec.dashboard.models.BarbeiroResponse
import br.fatec.dashboard.ui.theme.UpBarberBorder
import br.fatec.dashboard.ui.theme.UpBarberSurface
import br.fatec.dashboard.ui.theme.UpBarberTextSecondary
import br.fatec.dashboard.ui.theme.UpBarberYellow
import br.fatec.dashboard.viewmodels.BarbeirosViewModel

@Composable
fun BarbeirosScreen(viewModel: BarbeirosViewModel) {
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(40.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
            Column {
                Text("Gestão de Barbeiros", color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.Bold)
                Text("Gerencie a equipe de master barbers e suas alocações.", color = Color.Gray, fontSize = 16.sp)
            }
            Button(
                onClick = { /* Abriria um modal de adição */ },
                colors = ButtonDefaults.buttonColors(containerColor = UpBarberYellow, contentColor = Color(0xFF3A3000)),
                shape = RoundedCornerShape(4.dp),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 12.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("ADICIONAR BARBEIRO", fontWeight = FontWeight.Bold, fontSize = 12.sp)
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

        // Tabela
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(UpBarberSurface)
                .padding(bottom = 16.dp)
        ) {
            // Cabeçalho
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF201F1F))
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("NOME", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(2f))
                Text("TELEFONE", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("UNIDADE", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("AÇÕES", color = UpBarberTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f), textAlign = androidx.compose.ui.text.style.TextAlign.End)
            }

            Divider(color = UpBarberBorder)

            LazyColumn {
                items(uiState.barbeiros) { barbeiro ->
                    BarbeiroRow(barbeiro, onDelete = { viewModel.deletarBarbeiro(barbeiro.id) })
                    Divider(color = UpBarberBorder)
                }
                
                // Mocks se estiver vazio só para ilustrar já que a API visual é mockada
                if (uiState.barbeiros.isEmpty()) {
                    item {
                        Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                            Text("Nenhum barbeiro cadastrado no sistema.", color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BarbeiroRow(barbeiro: BarbeiroResponse, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Nome
        Row(modifier = Modifier.weight(2f), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF2A2A2A)),
                contentAlignment = Alignment.Center
            ) {
                Text(barbeiro.nome.take(2).uppercase(), color = UpBarberYellow, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(barbeiro.nome, color = Color.White, fontWeight = FontWeight.Medium, fontSize = 16.sp)
                Text("Master Barber", color = Color.Gray, fontSize = 12.sp)
            }
        }

        // Telefone
        Text(barbeiro.telefone, color = UpBarberTextSecondary, fontSize = 14.sp, modifier = Modifier.weight(1f))

        // Unidade
        Box(modifier = Modifier.weight(1f)) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFF2A2A2A))
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                Text(barbeiro.unidade.name, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
        }

        // Ações
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.End) {
            IconButton(onClick = { /* Edit */ }) {
                Icon(Icons.Default.Edit, contentDescription = "Editar", tint = UpBarberTextSecondary)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Deletar", tint = Color.Red)
            }
        }
    }
}
