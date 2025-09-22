*** Variables ***
# Elementos da página de recomendações (recomendacoes.html)

# Título e cabeçalho
${RECOMMENDATIONS_TITLE_LOCATOR}   h2:has-text("Assista agora")
${PAGE_HEADER_LOCATOR}             header

# Lista de recomendações
${RECOMMENDATIONS_LIST_LOCATOR}    .movie-list
${RECOMMENDATION_CARD_LOCATOR}     .movie
${RECOMMENDATION_TITLE_LOCATOR}    .movie h3
${RECOMMENDATION_POSTER_LOCATOR}   .movie img
${RECOMMENDATION_INFO_LOCATOR}     .movie .movie-info

# Navegação
${BACK_BUTTON_LOCATOR}             a:has-text("Voltar"), button:has-text("Voltar"), text=Voltar

# Mensagens de status
${NO_RECOMMENDATIONS_LOCATOR}      .no-recommendations
${ERROR_MESSAGE_LOCATOR}           .error-message

*** Keywords ***
Get Recommendation Card By Index
    [Arguments]    ${index}
    [Documentation]    Retorna o localizador de um card de recomendação específico
    ${locator}=    Set Variable    .movie-list .movie:nth-child(${index})
    RETURN    ${locator}

Get Recommendation Title By Index
    [Arguments]    ${index}
    [Documentation]    Retorna o localizador do título de uma recomendação específica
    ${locator}=    Set Variable    .movie-list .movie:nth-child(${index}) h3
    RETURN    ${locator}

Verify Recommendations Count
    [Arguments]    ${expected_count}
    [Documentation]    Verifica se o número de recomendações está correto
    ${actual_count}=    Get Element Count    ${RECOMMENDATION_CARD_LOCATOR}
    Should Be Equal As Numbers    ${actual_count}    ${expected_count}