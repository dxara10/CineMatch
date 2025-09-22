# CineMatch - Sistema de Recomendação de Filmes

## Visão Geral

CineMatch é um sistema de recomendação de filmes que permite aos usuários avaliar filmes e receber recomendações personalizadas baseadas em suas preferências.

## Tecnologias Utilizadas

### Backend
- **Java 17** - Linguagem principal
- **Spring Boot 3.2.0** - Framework web
- **Spring Data JPA** - Persistência de dados
- **PostgreSQL** - Banco de dados principal
- **H2** - Banco de dados para testes
- **Maven** - Gerenciamento de dependências
- **Swagger/OpenAPI** - Documentação da API

### Frontend
- **HTML5/CSS3/JavaScript** - Interface do usuário
- **Vanilla JavaScript** - Sem frameworks adicionais

### Infraestrutura
- **Docker & Docker Compose** - Containerização
- **Nginx** - Servidor web para frontend

## Execução via Docker

### Pré-requisitos
- Docker
- Docker Compose

### Passos para execução

1. **Clone o repositório**
```bash
git clone <repository-url>
cd CineMatch
```

2. **Execute com Docker Compose**
```bash
docker-compose up --build
```

3. **Acesse a aplicação**
- Frontend: http://localhost
- Backend API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html

## Execução Local (Desenvolvimento)

### Pré-requisitos
- Java 17
- Maven 3.6+
- PostgreSQL 15+

### Backend

1. **Configure o banco de dados PostgreSQL**
```sql
CREATE DATABASE cinematch;
CREATE USER cinematch WITH PASSWORD 'cinematch123';
GRANT ALL PRIVILEGES ON DATABASE cinematch TO cinematch;
```

2. **Execute o backend**
```bash
mvn spring-boot:run
```

### Frontend

1. **Sirva os arquivos estáticos**
```bash
cd frontend
python -m http.server 3000
# ou use qualquer servidor web de sua preferência
```

2. **Acesse**: http://localhost:3000

## Arquitetura do Sistema

### Backend (Spring Boot)
```
src/main/java/com/cinematch/
├── controller/          # Controllers REST
├── service/            # Lógica de negócio
├── repository/         # Acesso a dados
├── model/             # Entidades JPA
├── dto/               # Objetos de transferência
└── config/            # Configurações
```

### Endpoints da API

#### Filmes
- `GET /api/movies` - Lista todos os filmes
- `GET /api/movies/search` - Busca filmes por filtros
- `GET /api/movies/genres` - Lista gêneros disponíveis
- `GET /api/movies/years` - Lista anos disponíveis

#### Avaliações
- `POST /api/ratings` - Avalia um filme
- `GET /api/ratings/count` - Conta avaliações do usuário
- `DELETE /api/ratings` - Remove todas as avaliações

#### Recomendações
- `GET /api/recommendations` - Obtém recomendações personalizadas

## Algoritmo de Recomendação (RN003)

### Funcionamento

1. **Pré-requisito**: Usuário deve avaliar pelo menos 5 filmes

2. **Cálculo do Score de Gênero**:
   - Média das avaliações por gênero
   - Gêneros não avaliados recebem score neutro (2.5)

3. **Score Final do Filme**:
   - `Score Final = (Score do Gênero × 0.7) + (Nota Global × 0.3)`

4. **Seleção dos Top 5**:
   - Máximo 3 filmes do mesmo gênero nas primeiras 4 posições
   - 5º filme segue regras especiais de desempate
   - Ordenação: Score Final > Nota Global > ID menor

5. **Casos Especiais**:
   - Todos os filmes avaliados: retorna melhores do gênero preferido
   - Nenhum filme disponível: mensagem apropriada

## Testes

### Executar Testes Unitários
```bash
mvn test
```

### Cobertura de Testes
```bash
mvn jacoco:report
```
Relatório disponível em: `target/site/jacoco/index.html`

### Estratégia de Testes

#### Testes Unitários
- **Foco**: Lógica de negócio (especialmente algoritmo de recomendação)
- **Cobertura**: Mínimo 80% no módulo de recomendação
- **Cenários**: Casos normais, bordas e exceções

#### Testes de Integração
- **Foco**: APIs e persistência
- **Banco**: H2 em memória
- **Validação**: Fluxos completos

## Funcionalidades Implementadas

### Requisitos Funcionais ✅
- **RF001**: Catálogo de filmes com filtros
- **RF002**: Sistema de avaliação (1-5 estrelas)
- **RF003**: Algoritmo de recomendação RN003

### Requisitos Não Funcionais ✅
- **RQNF1**: Backend Java + Frontend JS + PostgreSQL
- **RQNF2**: Dockerização completa
- **RQNF3**: Testes unitários com cobertura
- **RQNF4**: Códigos HTTP adequados
- **RQNF5**: Tratamento de erros no frontend
- **RQNF6**: Documentação no README

## Metodologia de Desenvolvimento

### TDD (Test-Driven Development)
1. **Red**: Escrever teste que falha
2. **Green**: Implementar código mínimo para passar
3. **Refactor**: Melhorar sem quebrar testes

### Mitigação de Viés
- Testes escritos antes da implementação
- Casos de teste abrangentes (normais, bordas, exceções)
- Revisão sistemática do código
- Documentação de limitações conhecidas

## Estrutura do Banco de Dados

### Tabela: movies
```sql
CREATE TABLE movies (
    id BIGINT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    genero VARCHAR(100) NOT NULL,
    ano INTEGER NOT NULL,
    nota DECIMAL(2,1) NOT NULL,
    poster_url VARCHAR(500)
);
```

### Tabela: user_ratings
```sql
CREATE TABLE user_ratings (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    movie_id BIGINT NOT NULL,
    rating INTEGER NOT NULL CHECK (rating >= 1 AND rating <= 5)
);
```

## Limitações Conhecidas

### Funcionais
- Sistema single-user (sem autenticação)
- Catálogo fixo (30 filmes)
- Algoritmo básico de recomendação

### Técnicas
- Frontend sem framework moderno
- Sem cache de recomendações
- Sem paginação otimizada

## Melhorias Futuras

### Curto Prazo
1. **Performance**: Cache de recomendações
2. **UX**: Loading states e feedback visual
3. **Validação**: Validação client-side mais robusta

### Médio Prazo
1. **Arquitetura**: Migração para React/Vue.js
2. **Funcionalidades**: Sistema multi-usuário
3. **Algoritmo**: ML para recomendações avançadas

### Longo Prazo
1. **Escalabilidade**: Microserviços
2. **Dados**: Integração com APIs externas (TMDB)
3. **Analytics**: Métricas de uso e eficácia

## Contribuição

1. Fork o projeto
2. Crie uma branch para sua feature
3. Commit suas mudanças
4. Push para a branch
5. Abra um Pull Request

## Licença

Este projeto está sob a licença MIT. Veja o arquivo LICENSE para detalhes.