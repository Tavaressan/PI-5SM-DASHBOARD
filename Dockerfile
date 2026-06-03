# Estágio de Build — otimizado com cache de dependências (wasmJs)
FROM gradle:8.9-jdk17 AS builder
WORKDIR /app

# 1. Copiar APENAS arquivos de config para cachear dependências entre builds
COPY build.gradle.kts settings.gradle.kts gradle.properties ./
COPY kotlin-js-store/ kotlin-js-store/

# 2. Resolver dependências e atualizar yarn lock (esta camada só é reconstruída quando build.gradle.kts muda)
RUN --mount=type=cache,target=/home/gradle/.gradle \
    gradle kotlinUpgradeYarnLock --no-daemon 2>/dev/null || true

# 3. Copiar código-fonte (muda com frequência, mas dependências já estão cacheadas)
COPY src/ src/

# 4. Build real
RUN --mount=type=cache,target=/home/gradle/.gradle \
    gradle wasmJsBrowserDistribution --no-daemon

# Servindo no Nginx puro
FROM nginx:alpine
COPY --from=builder /app/build/dist/wasmJs/productionExecutable /usr/share/nginx/html
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]
