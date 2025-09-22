# CineMatch - Automação de Testes com Robot Framework

Este projeto contém a automação de testes para o sistema CineMatch, implementada com Robot Framework para testes de API e End-to-End.

## 📁 Estrutura do Projeto

```
robot-tests/
├── resources/
│   ├── api_keywords.robot           # Palavras-chave para testes da API
│   ├── frontend_keywords.robot      # Palavras-chave para interações do frontend
│   └── common_variables.robot       # Variáveis globais (URLs, credenciais)
├── page_objects/
│   ├── catalog_page.robot           # Elementos e ações da página de catálogo
│   └── recommendations_page.robot   # Elementos e ações da página de recomendações
├── test_suites/
│   ├── api_tests.robot              # Cenários de teste da API
│   └── e2e_tests.robot              # Cenários de teste End-to-End
├── requirements.txt                 # Dependências Python
├── run_tests.sh                     # Script para executar os testes
└── README.md                        # Este arquivo
```

## 🚀 Pré-requisitos

- Python 3.8+
- Docker e Docker Compose
- Containers CineMatch rodando:
  - `cinematch-frontend` (porta 80)
  - `cinematch-db` (porta 5432)

## 📦 Instalação

1. **Clone ou navegue até o diretório do projeto:**
   ```bash
   cd /home/cortes/Documents/Douglas/Trabalhos\ e\ Projetos/CineMatch/TestCine/robot-tests
   ```

2. **Instale as dependências:**
   ```bash
   pip install -r requirements.txt
   rfbrowser init  # Instala browsers do Playwright
   ```

3. **Verifique se os containers estão rodando:**
   ```bash
   docker ps
   ```

## 🧪 Executando os Testes

### Opção 1: Script Automatizado (Recomendado)

```bash
# Executar todos os testes
./run_tests.sh

# Executar apenas testes da API
./run_tests.sh api

# Executar apenas testes End-to-End
./run_tests.sh e2e
```

### Opção 2: Comandos Robot Framework

```bash
# Todos os testes
robot --outputdir results test_suites/

# Apenas testes da API
robot --outputdir results/api --include api test_suites/api_tests.robot

# Apenas testes E2E
robot --outputdir results/e2e --include e2e test_suites/e2e_tests.robot
```

## 📊 Relatórios

Os relatórios são gerados automaticamente em:
- `results/` - Relatórios individuais
- `results/consolidated/` - Relatório consolidado (quando usando o script)

Abra o arquivo `report.html` no navegador para visualizar os resultados.

## 🧪 Cenários de Teste

### Testes da API (`api_tests.robot`)

1. **Validar Recomendação - Cenário de Exemplo da Prova**
   - Testa algoritmo com dados específicos
   - Valida ordem dos filmes recomendados (IDs 8, 9, 10, 12, 21)

2. **Validar Mensagem de Erro - Menos de 5 Avaliações**
   - Testa erro 400 quando usuário tem < 5 avaliações

3. **Validar Endpoint de Filmes**
   - Testa listagem completa de filmes

4. **Validar Contagem de Avaliações**
   - Testa endpoint `/api/ratings/count`

5. **Validar Limpeza de Avaliações**
   - Testa funcionalidade DELETE `/api/ratings`

6. **Validar Endpoints de Filtros**
   - Testa endpoints de gêneros e anos

7. **Validar Avaliação Inválida**
   - Testa comportamento com dados inválidos

### Testes End-to-End (`e2e_tests.robot`)

1. **Fluxo Principal - Gerar Recomendações**
   - Avalia 5 filmes e gera recomendações

2. **Validação da Filtragem por Gênero**
   - Testa filtros de gênero na interface

3. **Validação da Busca por Título**
   - Testa campo de busca

4. **Funcionalidade de Desfazer Avaliações**
   - Testa botão "Desfazer Avaliações"

5. **Validação de Erro - Menos de 5 Avaliações**
   - Testa comportamento da interface com < 5 avaliações

6. **Navegação Entre Páginas**
   - Testa navegação catálogo ↔ recomendações

7. **Validação de Elementos da Interface**
   - Verifica presença de elementos essenciais

8. **Validação de Responsividade Básica**
   - Testa em diferentes tamanhos de tela

## 🎯 Tags dos Testes

- `api` - Testes de API
- `e2e` - Testes End-to-End
- `positive` - Cenários de sucesso
- `negative` - Cenários de erro
- `recommendations` - Testes de recomendação
- `ratings` - Testes de avaliação
- `filters` - Testes de filtros
- `navigation` - Testes de navegação

## 🔧 Configurações

### URLs e Endpoints
- Frontend: `http://localhost`
- API Base: `http://localhost/api`
- Endpoints principais:
  - `/api/movies` - Listagem de filmes
  - `/api/ratings` - Avaliações
  - `/api/recommendations` - Recomendações

### Navegadores Suportados
- Chromium (padrão)
- Firefox
- WebKit (Safari)

Para alterar o navegador, modifique a variável `${BROWSER}` em `common_variables.robot`.

### Vantagens do Playwright
- **Mais rápido**: Execução mais eficiente que Selenium
- **Auto-wait**: Aguarda automaticamente elementos estarem prontos
- **Screenshots**: Captura automática em falhas
- **Network interception**: Controle de requisições de rede
- **Mobile testing**: Simulação de dispositivos móveis
- **Headless/headed**: Fácil alternância entre modos

## 🐛 Troubleshooting

### Containers não estão rodando
```bash
docker ps
# Se não aparecer cinematch-frontend e cinematch-db, inicie-os
```

### Erro de dependências
```bash
pip install --upgrade -r requirements.txt
```

### Erro de Browsers
```bash
# Reinstale os browsers do Playwright
rfbrowser init
```

### Testes E2E falhando
- Verifique se o frontend está acessível em `http://localhost`
- Confirme que não há popups ou elementos bloqueando a interface
- Aumente o timeout se necessário em `common_variables.robot`

## 📈 Métricas de Cobertura

### Cobertura de Testes da API
- ✅ GET /api/movies
- ✅ POST /api/ratings
- ✅ GET /api/recommendations
- ✅ GET /api/ratings/count
- ✅ DELETE /api/ratings
- ✅ GET /api/movies/genres
- ✅ GET /api/movies/years

### Cobertura de Testes E2E
- ✅ Fluxo principal de recomendação
- ✅ Filtros e busca
- ✅ Navegação entre páginas
- ✅ Tratamento de erros
- ✅ Responsividade básica

## 🚀 Próximos Passos

1. **Integração com CI/CD**
   - Configurar pipeline Jenkins/GitHub Actions
   - Executar testes automaticamente

2. **Testes de Performance**
   - Implementar testes de carga
   - Monitorar tempo de resposta

3. **Testes de Acessibilidade**
   - Validar WCAG 2.1
   - Testes com leitores de tela

4. **Testes de Segurança**
   - Validar sanitização de inputs
   - Testes de injeção SQL

## 📞 Suporte

Para dúvidas ou problemas:
1. Verifique os logs em `results/`
2. Consulte a documentação do Robot Framework
3. Verifique se todos os containers estão funcionando

---

**Desenvolvido para o projeto CineMatch - Sistema de Recomendação de Filmes**