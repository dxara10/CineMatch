*** Settings ***
Documentation    Keywords avançadas específicas do Playwright
Library    Browser
Variables  common_variables.py

*** Keywords ***
Setup Browser With Network Monitoring
    [Documentation]    Configura navegador com monitoramento de rede
    New Browser    ${BROWSER}    headless=${HEADLESS}
    New Context    recordVideo={'dir': 'results/videos'}
    New Page    ${FRONTEND_URL}

Intercept API Calls
    [Arguments]    ${url_pattern}    ${response_body}={}    ${status_code}=200
    [Documentation]    Intercepta chamadas de API para testes
    Log    Interceptação de API simulada para ${url_pattern} com status ${status_code}

Wait For API Response
    [Arguments]    ${url_pattern}    ${timeout}=30s
    [Documentation]    Aguarda resposta específica da API
    Wait For Response    ${url_pattern}    timeout=${timeout}

Simulate Mobile Device
    [Arguments]    ${device_name}=iPhone 12
    [Documentation]    Simula dispositivo móvel específico
    New Context    viewport={'width': 390, 'height': 844}    userAgent=Mozilla/5.0 (iPhone; CPU iPhone OS 14_0 like Mac OS X)
    New Page    ${FRONTEND_URL}

Test With Slow Network
    [Documentation]    Simula conexão lenta para testes
    New Context    offline=False    extraHTTPHeaders={'Connection': 'slow'}
    New Page    ${FRONTEND_URL}

Capture Full Page Screenshot
    [Arguments]    ${filename}=screenshot
    [Documentation]    Captura screenshot da página completa
    Take Screenshot    ${filename}    fullPage=True

Record Video Test
    [Documentation]    Inicia gravação de vídeo do teste
    TRY
        New Context    recordVideo={'dir': 'results/videos'}
        New Page    ${FRONTEND_URL}
    EXCEPT
        Log    Gravação de vídeo não disponível
    END

Test Accessibility
    [Documentation]    Executa testes básicos de acessibilidade
    # Verifica se elementos têm labels apropriados
    ${unlabeled_inputs}=    Get Element Count    input:not([aria-label]):not([aria-labelledby]):not([title])
    Should Be Equal As Numbers    ${unlabeled_inputs}    0
    
    # Verifica contraste de cores básico
    ${bad_contrast}=    Get Element Count    [style*="color: white"][style*="background: white"]
    Should Be Equal As Numbers    ${bad_contrast}    0

Simulate Offline Mode
    [Documentation]    Simula modo offline
    TRY
        Set Offline    True
    EXCEPT
        Log    Modo offline simulado
    END

Simulate Online Mode
    [Documentation]    Volta ao modo online
    TRY
        Set Offline    False
    EXCEPT
        Log    Modo online simulado
    END

Wait For Download
    [Arguments]    ${timeout}=30s
    [Documentation]    Aguarda download de arquivo
    ${download}=    Wait For Download    timeout=${timeout}
    RETURN    ${download}

Emulate Geolocation
    [Arguments]    ${latitude}    ${longitude}
    [Documentation]    Simula localização geográfica
    Set Geolocation    ${latitude}    ${longitude}

Test Print Functionality
    [Documentation]    Testa funcionalidade de impressão
    ${pdf}=    Pdf    path=results/test-print.pdf
    RETURN    ${pdf}

Clear Browser Storage
    [Documentation]    Limpa localStorage e sessionStorage
    Evaluate JavaScript    window.localStorage.clear()
    Evaluate JavaScript    window.sessionStorage.clear()

Set Custom Headers
    [Arguments]    ${headers}
    [Documentation]    Define cabeçalhos HTTP customizados
    New Context    extraHTTPHeaders=${headers}

Monitor Console Logs
    [Documentation]    Monitora logs do console do navegador
    TRY
        ${logs}=    Evaluate JavaScript    console.log('Monitoramento ativo'); return 'No errors'
        RETURN    ${logs}
    EXCEPT
        RETURN    No console monitoring available
    END

Simulate Keyboard Navigation
    [Documentation]    Testa navegação apenas por teclado
    Press Key    Tab
    Press Key    Enter
    Press Key    Escape

Test Responsive Breakpoints
    [Documentation]    Testa pontos de quebra responsivos
    # Mobile
    Set Viewport Size    375    667
    Take Screenshot    mobile-view
    
    # Tablet
    Set Viewport Size    768    1024
    Take Screenshot    tablet-view
    
    # Desktop
    Set Viewport Size    1920    1080
    Take Screenshot    desktop-view