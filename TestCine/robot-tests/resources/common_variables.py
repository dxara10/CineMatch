# Variáveis comuns para os testes do CineMatch

# URLs da aplicação
BASE_URL = "http://localhost"
API_BASE_URL = "http://localhost:8080/api"
FRONTEND_URL = "http://localhost"

# Endpoints da API
MOVIES_ENDPOINT = f"{API_BASE_URL}/movies"
RATINGS_ENDPOINT = f"{API_BASE_URL}/ratings"
RECOMMENDATIONS_ENDPOINT = f"{API_BASE_URL}/recommendations"
GENRES_ENDPOINT = f"{API_BASE_URL}/movies/genres"
YEARS_ENDPOINT = f"{API_BASE_URL}/movies/years"
RATINGS_COUNT_ENDPOINT = f"{API_BASE_URL}/ratings/count"

# Configurações do navegador
BROWSER = "chromium"
HEADLESS = False
TIMEOUT = "2s"

# Dados de teste
MIN_RATINGS_REQUIRED = 5
MAX_RECOMMENDATIONS = 5
MAX_SAME_GENRE = 3

# Mensagens esperadas
ERROR_MIN_RATINGS = "Você precisa avaliar pelo menos 5 filmes para receber recomendações"
SUCCESS_RATING = "Avaliação registrada com sucesso"
SUCCESS_CLEAR_RATINGS = "Todas as avaliações foram removidas"