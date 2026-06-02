package br.fatec.dashboard.viewmodels

import br.fatec.dashboard.models.Servico
import br.fatec.dashboard.repositories.ServicoRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HistoricoUiState(
    val isLoading: Boolean = false,
    val servicos: List<Servico> = emptyList(),
    val error: String? = null
)

class HistoricoViewModel(
    private val repository: ServicoRepository = ServicoRepository(),
    private val coroutineScope: CoroutineScope
) {
    private val _uiState = MutableStateFlow(HistoricoUiState())
    val uiState: StateFlow<HistoricoUiState> = _uiState.asStateFlow()

    init {
        loadHistorico()
    }

    fun loadHistorico() {
        coroutineScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            try {
                val lista = repository.getServicos()
                // Em um app real, o endpoint já faria a paginação ou ordenação por data descendente
                val listaOrdenada = lista.sortedByDescending { it.dataServico } 
                _uiState.update { 
                    it.copy(isLoading = false, servicos = listaOrdenada) 
                }
            } catch(e: Exception) {
                _uiState.update { 
                    it.copy(isLoading = false, error = e.message ?: "Erro desconhecido") 
                }
            }
        }
    }

    fun deletarServico(id: Long) {
        coroutineScope.launch {
            try {
                repository.deleteServico(id.toString())
                loadHistorico()
            } catch(e: Exception) {
                _uiState.update { it.copy(error = "Erro ao deletar serviço.") }
            }
        }
    }
}
