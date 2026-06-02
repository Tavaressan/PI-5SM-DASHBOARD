package br.fatec.dashboard.repositories

import br.fatec.dashboard.models.BarbeiroRequest
import br.fatec.dashboard.models.BarbeiroResponse
import br.fatec.dashboard.models.BarbeiroUpdate
import br.fatec.dashboard.network.KtorClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody

class BarbeiroRepository {
    private val client = KtorClient.httpClient

    suspend fun getBarbeiros(): List<BarbeiroResponse> {
        return client.get("/api/barbeiro").body()
    }

    suspend fun getBarbeiro(id: String): BarbeiroResponse {
        return client.get("/api/barbeiro/$id").body()
    }

    suspend fun createBarbeiro(request: BarbeiroRequest): BarbeiroResponse {
        return client.post("/api/barbeiro") {
            setBody(request)
        }.body()
    }

    suspend fun updateBarbeiro(id: String, update: BarbeiroUpdate): BarbeiroResponse {
        return client.patch("/api/barbeiro/$id") {
            setBody(update)
        }.body()
    }

    suspend fun deleteBarbeiro(id: String) {
        client.delete("/api/barbeiro/$id")
    }
}
