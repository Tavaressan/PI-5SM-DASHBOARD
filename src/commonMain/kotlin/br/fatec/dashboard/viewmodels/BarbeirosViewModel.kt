package br.fatec.dashboard.viewmodels

import br.fatec.dashboard.models.BarbeiroResponse
import br.fatec.dashboard.repositories.BarbeiroRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class BarbeiroUiState(
    val isLoading: Boolean = false,
    val barbeiros: List<BarbeiroResponse> = emptyList(),
    val error: String? = null
)

class BarbeirosViewModel(
    private val repository: BarbeiroRepository = BarbeiroRepository(),
    private val coroutineScope: CoroutineScope
) {
    private val _uiState = MutableStateFlow(BarbeiroUiState())
    val uiState: StateFlow<BarbeiroUiState> = _uiState.asStateFlow()

    init {
        loadBarbeiros()
    }

    fun loadBarbeiros() {
        coroutineScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val lista = repository.getBarbeiros()
                _uiState.update { 
                    it.copy(isLoading = false, barbeiros = lista) 
                }
            } catch(e: Exception) {
                _uiState.update { 
                    it.copy(isLoading = false, error = e.message ?: "Erro desconhecido") 
                }
            }
        }
    }

    fun deletarBarbeiro(id: Long) {
        coroutineScope.launch {
            try {
                repository.deleteBarbeiro(id.toString())
                // Recarrega a lista apoś a deleção com sucesso
                loadBarbeiros()
            } catch(e: Exception) {
                _uiState.update { it.copy(error = "Erro ao deletar barbeiro.") }
            }
        }
    }
}
