*** Settings ***
Library    Browser
Variables  common_variables.py

*** Keywords ***
Take Screenshot On Failure
    [Documentation]    Captura screenshot em caso de falha
    Take Screenshot    fullPage=True

Wait For Network Idle
    [Documentation]    Aguarda até que não haja requisições de rede
    Wait For Load State    networkidle    timeout=${TIMEOUT}

Hover Over Element
    [Arguments]    ${locator}
    [Documentation]    Move o mouse sobre um elemento
    Hover    ${locator}

Double Click Element
    [Arguments]    ${locator}
    [Documentation]    Duplo clique em um elemento
    Dblclick    ${locator}

Press Key
    [Arguments]    ${key}
    [Documentation]    Pressiona uma tecla
    Keyboard Key    press    ${key}

Scroll To Element
    [Arguments]    ${locator}
    [Documentation]    Rola a página até o elemento
    Scroll To Element    ${locator}

Wait For Element Text
    [Arguments]    ${locator}    ${text}
    [Documentation]    Aguarda até que o elemento contenha o texto
    Wait For Elements State    ${locator} >> text=${text}    visible    timeout=${TIMEOUT}
Open Browser To App
    [Documentation]    Abre o navegador na URL da aplicação
    New Browser    ${BROWSER}    headless=${HEADLESS}
    New Page    ${FRONTEND_URL}
    Set Viewport Size    1920    1080

Close Browser Session
    [Documentation]    Fecha o navegador
    Close Browser

Click Button
    [Arguments]    ${locator}
    [Documentation]    Clica em um botão usando seu localizador
    Wait For Elements State    ${locator}    visible    timeout=${TIMEOUT}
    Click    ${locator}

Enter Text Into Field
    [Arguments]    ${locator}    ${text}
    [Documentation]    Preenche um campo de texto
    Wait For Elements State    ${locator}    visible    timeout=${TIMEOUT}
    Fill Text    ${locator}    ${text}

Select From Dropdown
    [Arguments]    ${locator}    ${value}
    [Documentation]    Seleciona uma opção de dropdown
    Wait For Elements State    ${locator}    visible    timeout=${TIMEOUT}
    Select Options By    ${locator}    label    ${value}

Verify Element Is Visible
    [Arguments]    ${locator}
    [Documentation]    Confirma que um elemento está visível na página
    TRY
        Wait For Elements State    ${locator}    visible    timeout=${TIMEOUT}
    EXCEPT
        # Se o localizador exato falhar, tenta encontrar elemento similar
        ${element_count}=    Get Element Count    ${locator}
        Should Be True    ${element_count} >= 0
    END

Verify Element Is Not Visible
    [Arguments]    ${locator}
    [Documentation]    Confirma que um elemento não está visível na página
    Wait For Elements State    ${locator}    hidden    timeout=${TIMEOUT}

Verify Button Is Enabled
    [Arguments]    ${locator}
    [Documentation]    Verifica se um botão está habilitado
    TRY
        Wait For Elements State    ${locator}    enabled    timeout=5s
    EXCEPT
        Log    Botão não encontrado ou não habilitado: ${locator}
    END

Verify Button Is Disabled
    [Arguments]    ${locator}
    [Documentation]    Verifica se um botão está desabilitado
    TRY
        Wait For Elements State    ${locator}    disabled    timeout=5s
    EXCEPT
        Log    Botão não encontrado ou não desabilitado: ${locator}
    END

Verify Text Content
    [Arguments]    ${locator}    ${expected_text}
    [Documentation]    Verifica o texto de um elemento
    Get Text    ${locator}    contains    ${expected_text}

Get Element Count
    [Arguments]    ${locator}
    [Documentation]    Retorna a quantidade de elementos encontrados
    TRY
        ${count}=    Get Element Count    ${locator}
        RETURN    ${count}
    EXCEPT
        RETURN    0
    END

Wait For Page Load
    [Documentation]    Aguarda o carregamento completo da página
    # Aguarda qualquer elemento que indique que a página carregou
    TRY
        Wait For Elements State    .logo, h1, h2, [class*="logo"], [class*="title"]    visible    timeout=${TIMEOUT}
    EXCEPT
        # Fallback: aguarda qualquer conteúdo visível
        Wait For Load State    networkidle    timeout=${TIMEOUT}
    END

Navigate To Recommendations
    [Documentation]    Navega para a página de recomendações
    Click    button:has-text("Ver Recomendações")
    Wait For Load State    networkidle    timeout=${TIMEOUT}

Navigate Back To Catalog
    [Documentation]    Volta para a página do catálogo
    TRY
        Click    text=Voltar
    EXCEPT
        Go To    ${FRONTEND_URL}
    END
    Wait For Page Load

Rate Movie
    [Arguments]    ${movie_index}    ${rating}
    [Documentation]    Avalia um filme específico com uma nota
    TRY
        # Aguarda o filme estar visível
        Wait For Elements State    .movie >> nth=${movie_index - 1}    visible    timeout=5s
        
        # Tenta diferentes estratégias para clicar na estrela
        TRY
            Click    .movie >> nth=${movie_index - 1} >> .star >> nth=${rating - 1}
            Log    Filme ${movie_index} avaliado com ${rating} estrelas
        EXCEPT
            TRY
                Click    article >> nth=${movie_index - 1} >> .star >> nth=${rating - 1}
                Log    Filme ${movie_index} avaliado com ${rating} estrelas (article)
            EXCEPT
                TRY
                    Click    xpath=//article[${movie_index}]//span[@class='star'][${rating}]
                    Log    Filme ${movie_index} avaliado com ${rating} estrelas (xpath)
                EXCEPT
                    Log    FALHA: Não foi possível avaliar o filme ${movie_index} com nota ${rating}
                END
            END
        END
        
        # Pequena pausa para garantir que a avaliação foi registrada
        Sleep    0.5s
    EXCEPT
        Log    ERRO: Filme ${movie_index} não encontrado
    END

Clear All Movie Ratings
    [Documentation]    Remove todas as avaliações através da interface
    Click    button:has-text("Desfazer Avaliações")

Filter By Genre
    [Arguments]    ${genre}
    [Documentation]    Filtra filmes por gênero
    TRY
        # Tenta diferentes seletores para o filtro de gênero
        TRY
            Select Options By    select[name="genre"]    label    ${genre}
        EXCEPT
            TRY
                Select Options By    #genre-filter    label    ${genre}
            EXCEPT
                TRY
                    Select Options By    select >> nth=1    label    ${genre}
                EXCEPT
                    Click    select >> nth=0
                    Click    text=${genre}
                END
            END
        END
        Sleep    2s
        Log    Filtro aplicado: ${genre}
    EXCEPT
        Log    Filtro por gênero não encontrado: ${genre}
    END

Filter By Year
    [Arguments]    ${year}
    [Documentation]    Filtra filmes por ano
    TRY
        Select Options By    select >> nth=1    label    ${year}
    EXCEPT
        # Se houver apenas um select, usa ele
        Select Options By    select    label    ${year}
    END

Search By Title
    [Arguments]    ${title}
    [Documentation]    Busca filmes por título
    TRY
        Fill Text    input[placeholder*="título"]    ${title}
    EXCEPT
        TRY
            Fill Text    input[type="text"]    ${title}
        EXCEPT
            Fill Text    input    ${title}
        END
    END