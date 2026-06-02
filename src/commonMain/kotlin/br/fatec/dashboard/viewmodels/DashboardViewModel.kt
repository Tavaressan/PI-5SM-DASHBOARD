package br.fatec.dashboard.viewmodels

import br.fatec.dashboard.models.Servico
import br.fatec.dashboard.repositories.ServicoRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DashboardUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val faturamentoDia: Double = 0.0,
    val faturamentoMes: Double = 0.0,
    val quantidadeCortes: Int = 0,
    // Agrupamento para gráficos (ex: PIX -> 1500.0, CARTAO -> 850.0)
    val faturamentoPorMetodoPagamento: Map<String, Double> = emptyMap(),
    // Para auxiliar no número de transações por método (opcional)
    val quantidadePorMetodoPagamento: Map<String, Int> = emptyMap()
)

class DashboardViewModel(
    private val servicoRepository: ServicoRepository = ServicoRepository(),
    // O CoroutineScope idealmente deve ser fornecido via injeção de dependência 
    // ou extensão de ViewModel do AndroidX pareada para KMP.
    private val coroutineScope: CoroutineScope
) {
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboardData()
    }

    fun loadDashboardData() {
        coroutineScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            try {
                // Em um cenário real, estas chamadas poderiam rodar em paralelo usando `async`
                val servicosMes = servicoRepository.getServicos()
                val servicosHoje = servicoRepository.getServicosHoje()

                // Cálculo do faturamento do dia (soma dos valores dos serviços de hoje)
                val faturamentoDia = servicosHoje.sumOf { it.valor }
                
                // Cálculo do faturamento do mês (soma dos valores de todos os serviços retornados)
                val faturamentoMes = servicosMes.sumOf { it.valor }
                
                // Quantidade total de serviços
                val quantidadeCortes = servicosMes.size

                // Agrupando pelo método de pagamento e somando o valor de cada grupo (ex: PIX vs Cartão)
                val faturamentoPorMetodo = servicosMes.groupBy { 
                    it.metodoPagamento.uppercase().trim()
                }.mapValues { entry -> 
                    entry.value.sumOf { it.valor } 
                }

                val quantidadePorMetodo = servicosMes.groupBy { 
                    it.metodoPagamento.uppercase().trim()
                }.mapValues { entry -> 
                    entry.value.size 
                }

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        faturamentoDia = faturamentoDia,
                        faturamentoMes = faturamentoMes,
                        quantidadeCortes = quantidadeCortes,
                        faturamentoPorMetodoPagamento = faturamentoPorMetodo,
                        quantidadePorMetodoPagamento = quantidadePorMetodo
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false, 
                        error = e.message ?: "Erro desconhecido ao carregar o dashboard."
                    )
                }
            }
        }
    }
}
