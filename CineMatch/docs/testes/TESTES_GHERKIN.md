# Documentação de Testes em Gherkin - CineMatch

## Cenários de Teste do Sistema de Recomendação

### Teste 1: Validação de Pré-requisito de Avaliações

**Arquivo:** `RecommendationServiceTest.java`  
**Método:** `shouldThrowExceptionWhenLessThan5Ratings`

```gherkin
Feature: Sistema de Recomendação - Validação de Pré-requisitos
  Como um usuário do sistema
  Eu quero receber recomendações apenas após avaliar filmes suficientes
  Para garantir que as recomendações sejam baseadas em dados adequados

  Scenario: Usuário com menos de 5 avaliações tenta obter recomendações
    Given que o usuário possui apenas 3 avaliações de filmes
    When o usuário solicita recomendações
    Then o sistema deve retornar uma exceção
    And a mensagem deve ser "Você precisa avaliar pelo menos 5 filmes para receber recomendações"
```

### Teste 2: Cálculo de Scores por Gênero

**Arquivo:** `RecommendationServiceTest.java`  
**Método:** `shouldCalculateGenreScoresCorrectly`

```gherkin
Feature: Sistema de Recomendação - Cálculo de Scores
  Como um sistema de recomendação
  Eu quero calcular scores por gênero baseado nas avaliações do usuário
  Para personalizar as recomendações de acordo com as preferências

  Scenario: Cálculo correto de scores de gênero
    Given que o usuário avaliou os seguintes filmes:
      | Filme        | Gênero           | Avaliação |
      | Matrix       | Ficção Científica| 5         |
      | Inception    | Ficção Científica| 4         |
      | Godfather    | Drama            | 5         |
      | Pulp Fiction | Drama            | 3         |
      | Die Hard     | Ação             | 2         |
    When o sistema calcula os scores por gênero
    Then o score de "Ficção Científica" deve ser 4.5
    And o score de "Drama" deve ser 4.0
    And o score de "Ação" deve ser 2.0
    And filmes não avaliados devem aparecer nas recomendações
```

### Teste 3: Limitação de Gênero nas Primeiras Posições

**Arquivo:** `RecommendationServiceTest.java`  
**Método:** `shouldLimitGenreToMaximum3Movies`

```gherkin
Feature: Sistema de Recomendação - Diversidade de Gêneros
  Como um usuário do sistema
  Eu quero que as recomendações tenham diversidade de gêneros
  Para evitar que todas as recomendações sejam do mesmo tipo

  Scenario: Limitação de filmes do mesmo gênero nas primeiras 4 posições
    Given que existem 5 filmes não avaliados do gênero "Ficção Científica":
      | Filme        | Nota Global |
      | Star Wars    | 4.8         |
      | Alien        | 4.6         |
      | Interstellar | 4.6         |
      | Blade Runner | 4.5         |
      | Avatar       | 4.4         |
    And o usuário tem preferência alta por "Ficção Científica" (score 4.5)
    When o sistema gera recomendações
    Then nas primeiras 4 posições deve haver no máximo 3 filmes de "Ficção Científica"
    And a 5ª posição pode ser de qualquer gênero
    And o total de recomendações deve ser 5
```

### Teste 4: Cenário com Todos os Filmes Avaliados

**Arquivo:** `RecommendationServiceTest.java`  
**Método:** `shouldReturnBestRatedWhenAllMoviesRated`

```gherkin
Feature: Sistema de Recomendação - Todos os Filmes Avaliados
  Como um usuário que já avaliou todos os filmes disponíveis
  Eu quero receber recomendações dos melhores filmes
  Para redescobrir filmes de alta qualidade

  Scenario: Recomendações quando todos os filmes foram avaliados
    Given que o usuário avaliou todos os 6 filmes disponíveis:
      | Filme        | Avaliação |
      | Matrix       | 5         |
      | Inception    | 4         |
      | Godfather    | 5         |
      | Pulp Fiction | 3         |
      | Die Hard     | 2         |
      | Terminator   | 4         |
    When o sistema gera recomendações
    Then deve retornar exatamente 5 filmes
    And o primeiro filme deve ser "Godfather" (maior nota global: 5.0)
    And os filmes devem estar ordenados por nota global decrescente
```

### Teste 5: Tratamento de Lista Vazia de Filmes Não Avaliados

**Arquivo:** `RecommendationServiceTest.java`  
**Método:** `shouldHandleEmptyUnratedMovies`

```gherkin
Feature: Sistema de Recomendação - Casos Extremos
  Como um sistema robusto
  Eu quero tratar adequadamente cenários com poucos filmes disponíveis
  Para manter a funcionalidade mesmo em condições limitadas

  Scenario: Tratamento quando não há filmes não avaliados suficientes
    Given que o usuário possui 5 avaliações válidas
    And existem apenas filmes já avaliados no catálogo
    When o sistema tenta gerar recomendações
    Then deve retornar uma lista de recomendações
    And a lista não deve estar vazia
    And deve conter no máximo 5 filmes
    And não deve gerar erros ou exceções
```

---

## Status dos Testes

| Cenário | Status | Cobertura | Observações |
|---------|--------|-----------|-------------|
| Validação de Pré-requisitos | ✅ PASSOU | 100% | Funcionando perfeitamente |
| Cálculo de Scores | ✅ PASSOU | 100% | Algoritmo correto |
| Todos Filmes Avaliados | ✅ PASSOU | 100% | Corrigido durante desenvolvimento |
| Lista Vazia | ✅ PASSOU | 100% | Tratamento robusto |
| Limitação de Gênero | ❌ FALHOU | 80% | **Bug identificado - requer correção** |

---

*Documentação Gherkin gerada em 14/09/2025*