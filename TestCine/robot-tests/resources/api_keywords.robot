*** Settings ***
Library    RequestsLibrary
Library    Collections
Variables  common_variables.py

*** Keywords ***
Create API Session
    [Documentation]    Configura a sessão de API para o backend
    RequestsLibrary.Create Session    cinematch    ${API_BASE_URL}    verify=False

Get All Movies
    [Documentation]    Envia uma requisição GET para o endpoint de filmes
    ${response}=    GET On Session    cinematch    /movies
    RETURN    ${response}

Post Movie Ratings
    [Arguments]    ${ratings_data}
    [Documentation]    Envia uma requisição POST com as avaliações do usuário
    ${headers}=    Create Dictionary    Content-Type=application/json
    ${response}=    POST On Session    cinematch    /ratings    json=${ratings_data}    headers=${headers}    expected_status=any
    RETURN    ${response}

Get Recommendations
    [Documentation]    Envia uma requisição GET para o endpoint de recomendações
    ${response}=    GET On Session    cinematch    /recommendations    expected_status=any
    RETURN    ${response}

Get Ratings Count
    [Documentation]    Obtém o número de avaliações do usuário
    ${response}=    GET On Session    cinematch    /ratings/count
    RETURN    ${response}

Clear All Ratings
    [Documentation]    Remove todas as avaliações do usuário
    ${response}=    DELETE On Session    cinematch    /ratings
    RETURN    ${response}

Get Movie Genres
    [Documentation]    Obtém lista de gêneros disponíveis
    ${response}=    GET On Session    cinematch    /movies/genres
    RETURN    ${response}

Get Movie Years
    [Documentation]    Obtém lista de anos disponíveis
    ${response}=    GET On Session    cinematch    /movies/years
    RETURN    ${response}

Validate Response Status
    [Arguments]    ${response}    ${expected_status}
    [Documentation]    Verifica se o código de status HTTP é o esperado
    Should Be Equal As Numbers    ${response.status_code}    ${expected_status}

Validate Json Content
    [Arguments]    ${response}    ${expected_content}=None
    [Documentation]    Valida o conteúdo da resposta JSON
    ${json_response}=    Set Variable    ${response.json()}
    
    IF    "${expected_content}" != "None"
        Should Be Equal    ${json_response}    ${expected_content}
    END
    
    RETURN    ${json_response}

Validate Recommendations Order
    [Arguments]    ${response}    ${expected_movie_ids}
    [Documentation]    Valida a ordem dos filmes recomendados
    ${json_response}=    Set Variable    ${response.json()}
    ${actual_ids}=    Create List
    
    FOR    ${movie}    IN    @{json_response}
        ${id_str}=    Convert To String    ${movie['id']}
        Append To List    ${actual_ids}    ${id_str}
    END
    
    Lists Should Be Equal    ${actual_ids}    ${expected_movie_ids}

Create Rating Data
    [Arguments]    ${movie_id}    ${rating}
    [Documentation]    Cria estrutura de dados para avaliação
    ${rating_data}=    Create Dictionary    movieId=${movie_id}    rating=${rating}
    RETURN    ${rating_data}

Post Multiple Ratings
    [Arguments]    @{ratings_list}
    [Documentation]    Envia múltiplas avaliações
    FOR    ${rating}    IN    @{ratings_list}
        ${response}=    Post Movie Ratings    ${rating}
        Validate Response Status    ${response}    200
    END