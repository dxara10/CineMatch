*** Variables ***
# Elementos da página de catálogo (index.html)

# Logo e navegação
${LOGO_LOCATOR}                    .logo

# Filtros
${TITLE_FILTER_LOCATOR}            input[placeholder*="título"], input[placeholder*="Título"], input[type="text"]
${GENRE_FILTER_LOCATOR}            select >> nth=0
${YEAR_FILTER_LOCATOR}             select >> nth=1

# Catálogo de filmes
${MOVIE_LIST_LOCATOR}              .movie-list, .grid, .movies, main
${MOVIE_CARD_LOCATOR}              .movie, .film, .card, article
${MOVIE_TITLE_LOCATOR}             h3, h2, .title, [class*="title"]
${MOVIE_RATING_LOCATOR}            [class*="rating"], .stars, .score
${MOVIE_POSTER_LOCATOR}            img

# Sistema de avaliação
${RATING_STARS_LOCATOR}            .rating-stars
${STAR_LOCATOR}                    .star
${USER_RATING_LOCATOR}             .user-rating

# Paginação
${PAGINATION_ACTIVE_LOCATOR}       .page.active
${PAGINATION_BUTTON_LOCATOR}       .page

# Botões de ação
${CLEAR_RATINGS_BUTTON_LOCATOR}    button:has-text("Desfazer Avaliações")
${RECOMMENDATIONS_BUTTON_LOCATOR}  button:has-text("Ver Recomendações")

# Mensagens de erro/status
${ERROR_MESSAGE_LOCATOR}           .error-message
${SUCCESS_MESSAGE_LOCATOR}         .success-message
${LOADING_LOCATOR}                 .loading

*** Keywords ***
Get Movie Card By Index
    [Arguments]    ${index}
    [Documentation]    Retorna o localizador de um card de filme específico
    ${locator}=    Set Variable    .movie:nth-child(${index})
    RETURN    ${locator}

Get Movie Title By Index
    [Arguments]    ${index}
    [Documentation]    Retorna o localizador do título de um filme específico
    ${locator}=    Set Variable    .movie:nth-child(${index}) h3
    RETURN    ${locator}

Get Movie Rating Stars By Index
    [Arguments]    ${index}
    [Documentation]    Retorna o localizador das estrelas de avaliação de um filme
    ${locator}=    Set Variable    .movie:nth-child(${index}) .rating-stars
    RETURN    ${locator}

Get Specific Star By Movie And Rating
    [Arguments]    ${movie_index}    ${star_rating}
    [Documentation]    Retorna o localizador de uma estrela específica de um filme
    ${locator}=    Set Variable    .movie:nth-child(${movie_index}) .rating-stars .star:nth-child(${star_rating})
    RETURN    ${locator}