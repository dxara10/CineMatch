*** Variables ***
# URLs da aplicação
${BASE_URL}           http://localhost
${API_BASE_URL}       http://localhost/api
${FRONTEND_URL}       http://localhost

# Endpoints da API
${MOVIES_ENDPOINT}        ${API_BASE_URL}/movies
${RATINGS_ENDPOINT}       ${API_BASE_URL}/ratings
${RECOMMENDATIONS_ENDPOINT}    ${API_BASE_URL}/recommendations
${GENRES_ENDPOINT}        ${API_BASE_URL}/movies/genres
${YEARS_ENDPOINT}         ${API_BASE_URL}/movies/years
${RATINGS_COUNT_ENDPOINT}     ${API_BASE_URL}/ratings/count

# Configurações do navegador
${BROWSER}            chromium
${HEADLESS}           False
${TIMEOUT}            10s

# Dados de teste
${MIN_RATINGS_REQUIRED}    5
${MAX_RECOMMENDATIONS}     5
${MAX_SAME_GENRE}         3

# Mensagens esperadas
${ERROR_MIN_RATINGS}      Você precisa avaliar pelo menos 5 filmes para receber recomendações
${SUCCESS_RATING}         Avaliação registrada com sucesso
${SUCCESS_CLEAR_RATINGS}  Todas as avaliações foram removidas