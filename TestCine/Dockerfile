# Dockerfile para Robot Framework + Playwright
FROM python:3.11-slim

# Instalar dependências do sistema
RUN apt-get update && apt-get install -y \
    wget \
    gnupg \
    ca-certificates \
    curl \
    && rm -rf /var/lib/apt/lists/*

# Definir diretório de trabalho
WORKDIR /app

# Copiar requirements
COPY robot-tests/requirements.txt .

# Instalar dependências Python
RUN pip install --no-cache-dir -r requirements.txt

# Instalar browsers do Playwright
RUN playwright install chromium
RUN playwright install-deps chromium

# Copiar código dos testes
COPY robot-tests/ ./robot-tests/

# Criar diretório de resultados
RUN mkdir -p /app/robot-tests/results

# Definir diretório de trabalho para testes
WORKDIR /app/robot-tests

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD curl -f http://localhost:8080/health || exit 1

# Comando padrão para executar testes
CMD ["robot", "--outputdir", "results", "test_suites/"]