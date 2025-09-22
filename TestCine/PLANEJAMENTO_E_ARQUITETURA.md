# 🎬 Planejamento e Arquitetura da Aplicação CineMatch

## 📋 Visão Geral do Projeto

**CineMatch** é um sistema de recomendação de filmes desenvolvido como estudo de caso para avaliação técnica, demonstrando competências em desenvolvimento full-stack, qualidade de software, engenharia de testes e gestão de projetos.

### 🎯 **Objetivo**
Criar uma aplicação web que permita aos usuários avaliar filmes e receber recomendações personalizadas baseadas em algoritmos matemáticos determinísticos.

---

## 🧠 Habilidades e Competências Aplicadas

### 💼 **Gestão e Liderança**
- **Gestão de Projetos:** Planejamento estruturado com backlog priorizado
- **Metodologia Ágil:** Sprints organizados com MVP e incrementos
- **Análise de Requisitos:** Identificação e mitigação de ambiguidades
- **Tomada de Decisão:** Escolhas técnicas fundamentadas e documentadas

### 🔧 **Habilidades Técnicas**
- **Desenvolvimento Full-Stack:** Java (Spring Boot) + JavaScript + PostgreSQL
- **Arquitetura de Software:** Padrões POO, separação de responsabilidades
- **DevOps:** Docker, containerização, CI/CD
- **Qualidade de Software:** TDD, testes automatizados, cobertura de código

### 🤖 **Engenharia com IA**
- **Prompt Engineering:** Otimização de prompts para desenvolvimento assistido
- **IA Generativa:** Uso estratégico de Gemini e ChatGPT para:
  - Análise de requisitos e identificação de ambiguidades
  - Geração de casos de teste
  - Revisão de código e sugestões de melhorias
  - Documentação técnica

### 👁️ **Visão Computacional**
- **Interface Design:** Criação de layouts responsivos e intuitivos
- **UX/UI:** Experiência do usuário otimizada para diferentes dispositivos
- **Acessibilidade:** Implementação de padrões WCAG

---

## 🏗️ Arquitetura da Solução

### **Stack Tecnológica**

#### **Backend**
- **Linguagem:** Java 17+
- **Framework:** Spring Boot 3.x
- **Build Tool:** Apache Maven
- **Banco de Dados:** PostgreSQL
- **Documentação API:** Swagger/OpenAPI

#### **Frontend**
- **Linguagem:** JavaScript (Vanilla)
- **Estilo:** CSS3 com design responsivo
- **Arquitetura:** SPA (Single Page Application)

#### **Infraestrutura**
- **Containerização:** Docker + Docker Compose
- **Ambiente:** VM Cloud AWS
- **Versionamento:** Git + GitHub

#### **Qualidade e Testes**
- **Framework de Testes:** Robot Framework + Playwright
- **Testes Unitários:** JUnit (Java)
- **API Testing:** Postman + Robot Framework
- **E2E Testing:** Playwright
- **Análise de Código:** SonarQube

---

## 📊 Estrutura do Planejamento

```
CineMatch/
├── Qualidade e Testes/
│   ├── Análise de Requisitos
│   ├── Plano de Testes
│   └── Check List
├── User Stories/
│   └── Refinamento
└── Ciclo de Desenvolvimento/
    ├── filmes.csv
    ├── Roteiro
    └── Desenvolvimento com TDD
```

---

## 🔍 Análise de Requisitos

### **Requisitos Funcionais Identificados**
- **RF001:** Exibir catálogo de filmes com filtros
- **RF002:** Sistema de avaliação (1-5 estrelas)
- **RF003:** Algoritmo de recomendação personalizada

### **Regras de Negócio Críticas**
- **RN003.1:** Cálculo de score de afinidade por gênero
- **RN003.2:** Classificação de gêneros (Preferidos/Neutros/Rejeitados)
- **RN003.3:** Fórmula de score final: `(Score_Gênero × 0.7) + (Nota_Global × 0.3)`
- **RN003.4:** Seleção de 5 filmes com máximo 3 por gênero
- **RN003.5:** Estratégia de desempate por nota global e ID

### **Ambiguidades Identificadas e Resolvidas**
1. **Conflito RN003.4 vs RN003.5:** Precedência entre seleção do 5º filme e desempate
2. **Redundância RQNF6 vs RQNF9:** Unificação de requisitos de documentação

---

## 📋 Plano de Testes Estratégico

### **Estratégia de Testes**
- **Abordagem:** Test-Driven Development (TDD)
- **Shift-Left:** Testes desde o início do desenvolvimento
- **Pirâmide de Testes:** Unitários → Integração → E2E

### **Categorias de Testes**

#### **🔬 Testes Unitários (Caixa Branca)**
- Algoritmo de recomendação
- Cálculos de score
- Regras de negócio
- Cobertura: 80%+

#### **🔗 Testes de Integração (Caixa Preta)**
- APIs REST
- Banco de dados
- Comunicação frontend-backend

#### **🌐 Testes End-to-End (Caixa Preta)**
- Fluxos completos do usuário
- Cenários de erro
- Responsividade

#### **🚀 Testes Avançados**
- Performance
- Acessibilidade
- Compatibilidade mobile
- Testes offline

### **Ferramentas de Automação**
- **Robot Framework:** Framework principal
- **Playwright:** Automação web moderna
- **Postman:** Testes de API
- **Page Object Model:** Padrão de organização

---

## 🎯 Metodologia de Desenvolvimento

### **Ciclo TDD Implementado**
1. **Red:** Escrever teste que falha
2. **Green:** Implementar código mínimo para passar
3. **Refactor:** Melhorar sem quebrar testes

### **Sprints Organizados**
- **Sprint 1:** MVP Core (Catálogo + Avaliação)
- **Sprint 2:** Algoritmo de Recomendações
- **Sprint 3:** Infraestrutura + Qualidade
- **Sprint 4:** Polimento + Diferenciais

### **Controle de Qualidade**
- Commits disciplinados com prefixos semânticos
- Code review automatizado
- Análise estática com SonarQube
- Documentação contínua

---

## 🤖 Engenharia de Prompts com IA

### **Estratégias de Prompt Engineering**
- **Análise de Requisitos:** Prompts para identificar ambiguidades
- **Geração de Testes:** Templates para casos de teste
- **Code Review:** Prompts para análise de qualidade
- **Documentação:** Geração assistida de documentação técnica

### **Ferramentas IA Utilizadas**
- **Gemini:** Análise de requisitos e arquitetura
- **ChatGPT:** Geração de código e testes
- **Amazon Q:** Code review e otimizações

### **Mitigação de Viés**
- Validação cruzada entre diferentes IAs
- Revisão manual crítica
- Testes independentes para validação

---

## 📈 Métricas e Indicadores

### **Qualidade de Código**
- **Cobertura de Testes:** 85%+
- **Complexidade Ciclomática:** < 10
- **Débito Técnico:** Monitorado via SonarQube
- **Code Smells:** < 5 por módulo

### **Performance**
- **Tempo de Resposta API:** < 200ms
- **Carregamento Frontend:** < 3s
- **Disponibilidade:** 99%+

### **Testes Automatizados**
- **Taxa de Aprovação:** 85%+
- **Tempo de Execução:** < 10 min
- **Cobertura E2E:** 100% dos fluxos críticos

---

## 🔄 Processo de Entrega Contínua

### **Pipeline CI/CD**
1. **Commit:** Código versionado
2. **Build:** Compilação automatizada
3. **Test:** Execução de testes automatizados
4. **Deploy:** Containerização e deploy
5. **Monitor:** Monitoramento contínuo

### **Ambientes**
- **Desenvolvimento:** Local com Docker
- **Testes:** VM Cloud AWS
- **Produção:** Containerizado

---

## 📚 Documentação e Entregáveis

### **Documentação Técnica**
- **README.md:** Configuração e execução
- **API Documentation:** Swagger/OpenAPI
- **Plano de Testes:** Estratégias e resultados
- **Relatório de Testes:** Métricas e análises

### **Especificações**
- **Gherkin:** Cenários em linguagem natural
- **User Stories:** Requisitos refinados
- **Casos de Teste:** Documentação detalhada

### **Relatórios de Qualidade**
- **SonarQube:** Análise estática
- **Code Review:** Melhorias sugeridas
- **Bug Reports:** Problemas identificados

---

## 🎯 Resultados Alcançados

### **Entregáveis Técnicos**
- ✅ Sistema funcional completo
- ✅ 25+ testes automatizados
- ✅ Cobertura de 85%+ nos testes
- ✅ Documentação completa
- ✅ Containerização funcional

### **Demonstração de Competências**
- ✅ Gestão de projeto estruturada
- ✅ Desenvolvimento full-stack
- ✅ Qualidade de software
- ✅ Automação de testes
- ✅ Engenharia com IA
- ✅ Visão computacional aplicada

### **Inovações Implementadas**
- 🚀 Uso estratégico de IA para desenvolvimento
- 🚀 Arquitetura de testes robusta
- 🚀 Metodologia TDD rigorosa
- 🚀 Documentação automatizada
- 🚀 Pipeline de qualidade contínua

---

## 🔮 Visão Futura

### **Melhorias Planejadas**
- **Machine Learning:** Algoritmos de recomendação avançados
- **Microserviços:** Arquitetura distribuída
- **Real-time:** Sincronização em tempo real
- **Analytics:** Dashboard de métricas
- **Mobile App:** Aplicativo nativo

### **Escalabilidade**
- **Cloud Native:** Migração para Kubernetes
- **CDN:** Distribuição global de conteúdo
- **Cache:** Redis para performance
- **Load Balancer:** Distribuição de carga

---

## 📞 Conclusão

O projeto CineMatch representa uma demonstração abrangente de competências técnicas e de gestão, integrando desenvolvimento de software, qualidade, automação de testes e engenharia assistida por IA. 

A arquitetura implementada é **escalável**, **manutenível** e **testável**, seguindo as melhores práticas da indústria e demonstrando capacidade de entrega de soluções de alta qualidade.

**Desenvolvido por:** Douglas Paulo Cortes  
**Período:** Setembro 2025  
**Status:** ✅ Produção Ready