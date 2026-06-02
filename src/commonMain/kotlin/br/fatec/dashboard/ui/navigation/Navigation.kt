package br.fatec.dashboard.ui.navigation

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Representa as telas disponíveis do seu Painel.
 */
enum class AppScreen {
    DASHBOARD, 
    BARBEIROS, 
    HISTORICO, 
    CLIENTES, 
    CONFIGURACOES
}

/**
 * Um gerenciador de roteamento supersimples nativo.
 */
object NavigationState {
    private val _currentScreen = MutableStateFlow(AppScreen.DASHBOARD)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }
}
