package br.fatec.dashboard.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.fatec.dashboard.ui.theme.UpBarberBorder
import br.fatec.dashboard.ui.theme.UpBarberSurface
import br.fatec.dashboard.ui.theme.UpBarberTextSecondary

@Composable
fun TopBar(title: String = "Painel de Controle") {
    var searchQuery by remember { mutableStateOf("") }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(Color(0xE6080808)) // Semi-transparent black similar to Tailwind backdrop
            .padding(horizontal = 32.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Lado Esquerdo: Busca e Título da Tela
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Search, contentDescription = "Buscar", tint = UpBarberTextSecondary)
            Spacer(modifier = Modifier.width(8.dp))
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text("Buscar...", color = UpBarberTextSecondary, fontSize = 14.sp) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                ),
                modifier = Modifier.width(200.dp)
            )
            Spacer(modifier = Modifier.width(24.dp))
            Text(title, color = br.fatec.dashboard.ui.theme.UpBarberYellow, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }

        // Lado Direito: Ações e Perfil
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Notifications, contentDescription = "Notificações", tint = UpBarberTextSecondary)
            }
            IconButton(onClick = {}) {
                Icon(Icons.Default.Logout, contentDescription = "Sair", tint = UpBarberTextSecondary)
            }
            
            Box(Modifier.height(32.dp).width(1.dp).background(UpBarberBorder).padding(horizontal = 16.dp))
            
            Spacer(modifier = Modifier.width(16.dp))
            Text("Admin", color = Color.White, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Spacer(modifier = Modifier.width(12.dp))
            
            // Avatar Placeholder
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(UpBarberSurface)
            )
        }
    }
}
