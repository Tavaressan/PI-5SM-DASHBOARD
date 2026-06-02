plugins {
    kotlin("multiplatform") version "2.0.20"
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.20"
    id("org.jetbrains.compose") version "1.7.0"
    kotlin("plugin.serialization") version "2.0.20"
}

repositories {
    google()
    mavenCentral()
    maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
}

kotlin {
    wasmJs {
        browser()
        binaries.executable()
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(compose.runtime)
                implementation(compose.foundation)
                implementation(compose.material3)
                // NOTA: materialIconsExtended é pesado (~3-5min extras no build).
                // Futuramente, considere substituir por ícones SVG inline para os poucos usados.
                implementation(compose.materialIconsExtended)
                implementation(compose.components.resources)
                
                // Ktor Client (v3.x — suporta wasmJs)
                implementation("io.ktor:ktor-client-core:3.0.2")
                implementation("io.ktor:ktor-client-content-negotiation:3.0.2")
                implementation("io.ktor:ktor-serialization-kotlinx-json:3.0.2")
                
                // Coroutines
                implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")
                
                // Serialization
                implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.1")
            }
        }

        val wasmJsMain by getting {
            dependencies {
                // Engine HTTP para browser (suporta wasmJs no Ktor 3.x)
                implementation("io.ktor:ktor-client-js:3.0.2")
            }
        }
    }
}
