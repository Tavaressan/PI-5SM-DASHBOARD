#!/bin/sh
# Obter o diretorio absoluto do script
SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"

# Evitar que o Git Bash no Windows converta caminhos de forma incorreta
export MSYS_NO_PATHCONV=1

# Detectar se o terminal suporta TTY iterativo
if [ -t 0 ] && [ -t 1 ]; then
  TTY_FLAGS="-it"
else
  TTY_FLAGS="-i"
fi

echo "Running Gradle task inside Docker container..."
docker run --rm $TTY_FLAGS \
  -v "$SCRIPT_DIR:/app" \
  -v "gradle-user-home:/home/gradle/.gradle" \
  -w /app \
  gradle:8.9-jdk17 \
  gradle "$@"
