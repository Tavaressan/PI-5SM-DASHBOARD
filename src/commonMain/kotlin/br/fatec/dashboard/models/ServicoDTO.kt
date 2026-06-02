package br.fatec.dashboard.models

import kotlinx.serialization.Serializable

@Serializable
data class Servico(
    val id: Long,
    val valor: Double,
    val dataServico: String, // O ideal é formatar como ISO-8601 ex: "2023-10-25T10:30:00Z" ou usar kotlinx.datetime.Instant
    val nomeCliente: String,
    val nomeBarbeiro: String,
    val statusPagamento: String, // ex: "PENDENTE", "PAGO"
    val metodoPagamento: String, // ex: "PIX", "CARTAO_CREDITO", "DINHEIRO"
    val produto: String? = null,
    val servico: String
)
