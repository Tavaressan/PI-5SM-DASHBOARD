package br.fatec.dashboard.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import br.fatec.dashboard.ui.components.Sidebar
import br.fatec.dashboard.ui.components.TopBar
import br.fatec.dashboard.ui.navigation.AppScreen
import br.fatec.dashboard.ui.navigation.NavigationState
import br.fatec.dashboard.ui.screens.BarbeirosScreen
import br.fatec.dashboard.ui.screens.DashboardScreen
import br.fatec.dashboard.ui.screens.HistoricoScreen
import br.fatec.dashboard.ui.theme.UpBarberBackground
import br.fatec.dashboard.viewmodels.BarbeirosViewModel
import br.fatec.dashboard.viewmodels.DashboardViewModel
import br.fatec.dashboard.viewmodels.HistoricoViewModel

@Composable
fun MainScreen() {
    val currentScreen by NavigationState.currentScreen.collectAsState()
    val coroutineScope = rememberCoroutineScope()

    // Inicialização Preguiçosa dos ViewModels para reter o estado durante a navegação,
    // Em um app real, seriam injetados com Koin/Kodein ou biblioteca Voyager/Decompose.
    val dashboardViewModel = remember { DashboardViewModel(coroutineScope = coroutineScope) }
    val barbeirosViewModel = remember { BarbeirosViewModel(coroutineScope = coroutineScope) }
    val historicoViewModel = remember { HistoricoViewModel(coroutineScope = coroutineScope) }

    Row(modifier = Modifier.fillMaxSize().background(UpBarberBackground)) {
        // Barra Lateral de Navegação
        Sidebar()

        // Área Principal
        Column(modifier = Modifier.weight(1f).fillMaxSize()) {
            TopBar(
                title = when (currentScreen) {
                    AppScreen.DASHBOARD -> "Painel de Controle"
                    AppScreen.BARBEIROS -> "Gestão de Barbeiros"
                    AppScreen.HISTORICO -> "Histórico de Serviços"
                    AppScreen.CLIENTES -> "Carteira de Clientes"
                    AppScreen.CONFIGURACOES -> "Configurações"
                }
            )

            // Canvas Principal (Troca de Telas)
            Box(modifier = Modifier.fillMaxSize()) {
                when (currentScreen) {
                    AppScreen.DASHBOARD -> DashboardScreen(dashboardViewModel)
                    AppScreen.BARBEIROS -> BarbeirosScreen(barbeirosViewModel)
                    AppScreen.HISTORICO -> HistoricoScreen(historicoViewModel)
                    else -> {
                        // Telas não implementadas
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Página ${currentScreen.name} em construção...", color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}
