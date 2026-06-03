package br.fatec.dashboard.repositories

import br.fatec.dashboard.models.Servico
import br.fatec.dashboard.network.KtorClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText

class ServicoRepository {
    private val client = KtorClient.httpClient

    suspend fun getServicos(): List<Servico> {
        return client.get("/api/servicos").body()
    }

    suspend fun getServicosHoje(): List<Servico> {
        val response = client.get("/api/servicos/hoje")
        val bodyString = response.bodyAsText()
        if (bodyString.trim().startsWith("{")) {
            return emptyList()
        }
        return kotlinx.serialization.json.Json {
            ignoreUnknownKeys = true
            isLenient = true
        }.decodeFromString<List<Servico>>(bodyString)
    }

    suspend fun createServico(servico: Servico): Servico {
        // Geralmente utilizamos um DTO específico de Request para a criação
        return client.post("/api/servicos") {
            setBody(servico)
        }.body()
    }

    suspend fun deleteServico(id: String) {
        client.delete("/api/servicos/$id")
    }
}
