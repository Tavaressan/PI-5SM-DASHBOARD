package br.fatec.dashboard.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import br.fatec.dashboard.ui.navigation.AppScreen
import br.fatec.dashboard.ui.navigation.NavigationState
import br.fatec.dashboard.ui.theme.UpBarberBorder
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import br.fatec.dashboard.ui.theme.UpBarberYellow
import org.jetbrains.compose.resources.painterResource
import pi_5sm_dashboard.generated.resources.Res
import pi_5sm_dashboard.generated.resources.logo_upbarber

@Composable
fun Sidebar() {
    val currentScreen by NavigationState.currentScreen.collectAsState()
    var isCollapsed by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .width(if (isCollapsed) 80.dp else 260.dp)
            .fillMaxHeight()
            .background(Color(0xFF18181A)) // Dark zinc background from original HTML
            .padding(vertical = 24.dp)
    ) {
        // Logo part
        Row(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .background(Color.Black)
            ) {
                Image(
                    painter = painterResource(Res.drawable.logo_upbarber),
                    contentDescription = "Logo Up Barber",
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("UP BARBER", color = UpBarberYellow, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            SidebarItem(
                title = "DASHBOARD", 
                icon = Icons.Default.Dashboard, 
                isSelected = currentScreen == AppScreen.DASHBOARD,
                onClick = { NavigationState.navigateTo(AppScreen.DASHBOARD) }
            )
            SidebarItem(
                title = "BARBEIROS", 
                icon = Icons.Default.ContentCut, 
                isSelected = currentScreen == AppScreen.BARBEIROS,
                onClick = { NavigationState.navigateTo(AppScreen.BARBEIROS) }
            )
            SidebarItem(
                title = "HISTÓRICO", 
                icon = Icons.Default.History, 
                isSelected = currentScreen == AppScreen.HISTORICO,
                onClick = { NavigationState.navigateTo(AppScreen.HISTORICO) }
            )
            SidebarItem(
                title = "CLIENTES", 
                icon = Icons.Default.Group, 
                isSelected = currentScreen == AppScreen.CLIENTES,
                onClick = { NavigationState.navigateTo(AppScreen.CLIENTES) }
            )
        }

        Divider(color = UpBarberBorder)
        
        // Settings footer
        SidebarItem(
            title = "CONFIGURAÇÕES", 
            icon = Icons.Default.Settings, 
            isSelected = currentScreen == AppScreen.CONFIGURACOES,
            onClick = { NavigationState.navigateTo(AppScreen.CONFIGURACOES) }
        )
    }
}

@Composable
fun SidebarItem(title: String, icon: ImageVector, isSelected: Boolean, onClick: () -> Unit) {
    val backgroundColor = if (isSelected) Color(0xFF2A2A2A) else Color.Transparent
    val contentColor = if (isSelected) UpBarberYellow else Color.Gray

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .background(backgroundColor)
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (isSelected) {
            Box(Modifier.width(4.dp).height(24.dp).background(UpBarberYellow).absoluteOffset(x = (-24).dp))
        }
        Icon(imageVector = icon, contentDescription = title, tint = contentColor)
        Spacer(modifier = Modifier.width(16.dp))
        Text(title, color = contentColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
    }
}
