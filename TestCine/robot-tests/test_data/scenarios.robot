*** Variables ***
# Cenários de teste específicos para validação

# Cenário de exemplo da prova - IDs esperados: 8, 9, 10, 12, 21
@{SCENARIO_EXAMPLE_RATINGS}    
...    {"movieId": 1, "rating": 5}
...    {"movieId": 2, "rating": 4}
...    {"movieId": 3, "rating": 5}
...    {"movieId": 4, "rating": 3}
...    {"movieId": 5, "rating": 4}

@{SCENARIO_EXAMPLE_EXPECTED_IDS}    8    9    10    12    21

# Cenário com poucos filmes avaliados (erro esperado)
@{SCENARIO_FEW_RATINGS}
...    {"movieId": 1, "rating": 5}
...    {"movieId": 2, "rating": 4}
...    {"movieId": 3, "rating": 5}
...    {"movieId": 4, "rating": 3}

# Cenário para testar máximo de filmes do mesmo gênero
@{SCENARIO_SAME_GENRE_TEST}
...    {"movieId": 1, "rating": 5}
...    {"movieId": 2, "rating": 5}
...    {"movieId": 3, "rating": 5}
...    {"movieId": 4, "rating": 5}
...    {"movieId": 5, "rating": 5}
...    {"movieId": 6, "rating": 5}

# Cenário para testar desempate por nota
@{SCENARIO_TIE_BREAKER}
...    {"movieId": 10, "rating": 3}
...    {"movieId": 11, "rating": 3}
...    {"movieId": 12, "rating": 3}
...    {"movieId": 13, "rating": 3}
...    {"movieId": 14, "rating": 3}

# Dados de filmes para validação (baseado no cinematch_movies.json)
&{MOVIE_DATA_SAMPLE}
...    id=1
...    nome=O Rei Leão
...    genero=Animação
...    ano=2019
...    nota=4.5

# Gêneros esperados no sistema
@{EXPECTED_GENRES}    Animação    Ação    Drama    Comédia    Ficção Científica    Terror    Romance

# Anos esperados no sistema (exemplo)
@{EXPECTED_YEARS}    2019    2018    2017    2016    2015    2014    2013    2012    2011    2010

*** Keywords ***
Get Scenario Example Ratings
    [Documentation]    Retorna as avaliações do cenário de exemplo
    RETURN    ${SCENARIO_EXAMPLE_RATINGS}

Get Scenario Example Expected IDs
    [Documentation]    Retorna os IDs esperados do cenário de exemplo
    RETURN    ${SCENARIO_EXAMPLE_EXPECTED_IDS}

Get Few Ratings Scenario
    [Documentation]    Retorna cenário com poucas avaliações
    RETURN    ${SCENARIO_FEW_RATINGS}

Create Test Rating
    [Arguments]    ${movie_id}    ${rating}
    [Documentation]    Cria um objeto de avaliação para teste
    ${rating_obj}=    Create Dictionary    movieId=${movie_id}    rating=${rating}
    RETURN    ${rating_obj}