package br.fatec.dashboard.models

import kotlinx.serialization.Serializable

@Serializable
enum class Unidade {
    MATRIZ,
    FILIAL_CENTRO,
    FILIAL_ZONA_SUL
    // Adicione outras unidades conforme sua regra de negócio
}
