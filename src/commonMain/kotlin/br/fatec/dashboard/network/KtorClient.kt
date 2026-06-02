package br.fatec.dashboard.network

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.URLProtocol
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

import io.ktor.client.request.url

/**
 * Singleton ou Provider para o Ktor HttpClient.
 */
object KtorClient {
    // Altere para a URL base real do seu backend Spring Boot
    private const val BASE_URL = "http://localhost:8081"

    val httpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                prettyPrint = true
                isLenient = true
                ignoreUnknownKeys = true // Importante para não quebrar caso a API envie campos adicionais
            })
        }
        
        defaultRequest {
            url(BASE_URL)
            header(HttpHeaders.ContentType, ContentType.Application.Json)
        }
    }
}
