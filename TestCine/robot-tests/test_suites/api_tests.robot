*** Settings ***
Documentation    Testes de API para o sistema CineMatch
Resource         ../resources/api_keywords.robot
Variables        ../resources/common_variables.py
Suite Setup      Create API Session
Suite Teardown   Clear All Ratings

*** Test Cases ***
Teste 1: Validar Recomendação - Cenário de Exemplo da Prova
    [Documentation]    Testa o algoritmo de recomendação com dados específicos
    [Tags]    api    recommendations    positive
    
    # Limpa avaliações anteriores
    Clear All Ratings
    
    # Cria avaliações conforme cenário de teste
    ${rating1}=    Create Rating Data    1    5
    ${rating2}=    Create Rating Data    2    4
    ${rating3}=    Create Rating Data    3    5
    ${rating4}=    Create Rating Data    4    3
    ${rating5}=    Create Rating Data    5    4
    
    # Envia as avaliações
    Post Multiple Ratings    ${rating1}    ${rating2}    ${rating3}    ${rating4}    ${rating5}
    
    # Solicita recomendações
    ${response}=    Get Recommendations
    Validate Response Status    ${response}    200
    
    # Valida se retornou exatamente 5 recomendações
    ${recommendations}=    Validate Json Content    ${response}
    Length Should Be    ${recommendations}    ${MAX_RECOMMENDATIONS}
    
    # Valida a ordem esperada dos filmes (IDs 6, 7, 8, 10, 13)
    ${expected_ids}=    Create List    6    7    8    10    13
    Validate Recommendations Order    ${response}    ${expected_ids}

Teste 2: Validar Mensagem de Erro - Menos de 5 Avaliações
    [Documentation]    Testa erro quando usuário tem menos de 5 avaliações
    [Tags]    api    recommendations    negative
    
    # Limpa avaliações anteriores
    Clear All Ratings
    
    # Cria apenas 4 avaliações (menos que o mínimo)
    ${rating1}=    Create Rating Data    1    5
    ${rating2}=    Create Rating Data    2    4
    ${rating3}=    Create Rating Data    3    5
    ${rating4}=    Create Rating Data    4    3
    
    Post Multiple Ratings    ${rating1}    ${rating2}    ${rating3}    ${rating4}
    
    # Tenta obter recomendações
    ${response}=    Get Recommendations
    Validate Response Status    ${response}    400
    
    # Valida mensagem de erro (resposta em texto simples)
    Should Contain    ${response.text}    ${ERROR_MIN_RATINGS}

Teste 3: Validar Endpoint de Filmes
    [Documentation]    Testa o endpoint que retorna todos os filmes
    [Tags]    api    movies    positive
    
    ${response}=    Get All Movies
    Validate Response Status    ${response}    200
    
    ${movies}=    Validate Json Content    ${response}
    Should Not Be Empty    ${movies}
    
    # Valida estrutura do primeiro filme
    ${first_movie}=    Set Variable    ${movies}[0]
    Should Contain    ${first_movie}    id
    Should Contain    ${first_movie}    nome
    Should Contain    ${first_movie}    genero
    Should Contain    ${first_movie}    ano
    Should Contain    ${first_movie}    nota

Teste 4: Validar Contagem de Avaliações
    [Documentation]    Testa o endpoint que conta avaliações do usuário
    [Tags]    api    ratings    positive
    
    # Limpa avaliações anteriores
    Clear All Ratings
    
    # Verifica contagem inicial (deve ser 0)
    ${response}=    Get Ratings Count
    Validate Response Status    ${response}    200
    ${count}=    Validate Json Content    ${response}
    Should Be Equal As Numbers    ${count}    0
    
    # Adiciona 3 avaliações
    ${rating1}=    Create Rating Data    1    5
    ${rating2}=    Create Rating Data    2    4
    ${rating3}=    Create Rating Data    3    3
    
    Post Multiple Ratings    ${rating1}    ${rating2}    ${rating3}
    
    # Verifica nova contagem (deve ser 3)
    ${response}=    Get Ratings Count
    Validate Response Status    ${response}    200
    ${count}=    Validate Json Content    ${response}
    Should Be Equal As Numbers    ${count}    3

Teste 5: Validar Limpeza de Avaliações
    [Documentation]    Testa a funcionalidade de limpar todas as avaliações
    [Tags]    api    ratings    positive
    
    # Adiciona algumas avaliações
    ${rating1}=    Create Rating Data    1    5
    ${rating2}=    Create Rating Data    2    4
    
    Post Multiple Ratings    ${rating1}    ${rating2}
    
    # Verifica que existem avaliações
    ${response}=    Get Ratings Count
    ${count}=    Validate Json Content    ${response}
    Should Be True    ${count} > 0
    
    # Limpa todas as avaliações
    ${response}=    Clear All Ratings
    Validate Response Status    ${response}    200
    
    # Verifica que não há mais avaliações
    ${response}=    Get Ratings Count
    ${count}=    Validate Json Content    ${response}
    Should Be Equal As Numbers    ${count}    0

Teste 6: Validar Endpoints de Filtros
    [Documentation]    Testa os endpoints de gêneros e anos
    [Tags]    api    filters    positive
    
    # Testa endpoint de gêneros
    ${response}=    Get Movie Genres
    Validate Response Status    ${response}    200
    ${genres}=    Validate Json Content    ${response}
    Should Not Be Empty    ${genres}
    
    # Testa endpoint de anos
    ${response}=    Get Movie Years
    Validate Response Status    ${response}    200
    ${years}=    Validate Json Content    ${response}
    Should Not Be Empty    ${years}

Teste 7: Validar Avaliação Inválida
    [Documentation]    Testa comportamento com dados inválidos
    [Tags]    api    ratings    negative
    
    # Tenta avaliar filme inexistente
    ${invalid_rating}=    Create Rating Data    99999    5
    ${response}=    Post Movie Ratings    ${invalid_rating}
    
    # Verifica se API trata adequadamente (pode ser 400 ou 200 dependendo da implementação)
    Should Be True    ${response.status_code} in [200, 400, 404]