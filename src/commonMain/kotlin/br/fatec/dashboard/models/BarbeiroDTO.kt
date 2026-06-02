package br.fatec.dashboard.models

import kotlinx.serialization.Serializable

@Serializable
data class BarbeiroResponse(
    val id: Long,
    val nome: String,
    val telefone: String,
    val unidade: Unidade
)

@Serializable
data class BarbeiroRequest(
    val nome: String,
    val telefone: String,
    val unidade: Unidade
)

@Serializable
data class BarbeiroUpdate(
    val nome: String? = null,
    val telefone: String? = null,
    val unidade: Unidade? = null
)
