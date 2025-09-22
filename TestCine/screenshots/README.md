# 📸 Screenshots do Projeto CineMatch

## 📁 Estrutura de Organização

```
screenshots/
├── bugs/           # Screenshots de bugs identificados
├── tests/          # Screenshots dos testes executados
├── interface/      # Screenshots da interface do usuário
└── api/           # Screenshots de testes de API (Postman, etc.)
```

## 🏷️ Convenção de Nomenclatura

### **Formato:** `[categoria]_[descrição]_[data].png`

**Exemplos:**
- `bug_api_invalid_id_20250914.png`
- `test_e2e_recommendations_20250914.png`
- `interface_catalog_desktop_20250914.png`
- `api_postman_ratings_error_20250914.png`

## 📋 Índice de Screenshots

### 🐛 **Bugs**
| Screenshot | Descrição | Bug Relacionado | Data |
|------------|-----------|-----------------|------|
| `bug_api_invalid_id_20250914.png` | API aceita ID inexistente | BUG 1 | 14/09/2025 |
| `bug_api_empty_body_20250914.png` | Body vazio na resposta | BUG 2 | 14/09/2025 |
| `bug_interface_unclickable_20250914.png` | Cards não clicáveis | BUG 3 | 14/09/2025 |

### 🧪 **Testes**
| Screenshot | Descrição | Teste Relacionado | Status |
|------------|-----------|-------------------|--------|
| `test_api_success_20250914.png` | Testes API passando | API-01 a API-07 | ✅ PASS |
| `test_e2e_recommendations_20250914.png` | Fluxo de recomendações | E2E-01 | ✅ PASS |
| `test_advanced_performance_20250914.png` | Teste de performance | ADV-02 | ✅ PASS |

### 🖥️ **Interface**
| Screenshot | Descrição | Resolução | Data |
|------------|-----------|-----------|------|
| `interface_catalog_desktop_20250914.png` | Catálogo - Desktop | 1920x1080 | 14/09/2025 |
| `interface_catalog_mobile_20250914.png` | Catálogo - Mobile | 375x667 | 14/09/2025 |
| `interface_recommendations_20250914.png` | Página de recomendações | 1920x1080 | 14/09/2025 |

### 🔌 **API**
| Screenshot | Descrição | Endpoint | Status |
|------------|-----------|----------|--------|
| `api_postman_movies_20250914.png` | GET /api/movies | /api/movies | 200 OK |
| `api_postman_ratings_20250914.png` | POST /api/ratings | /api/ratings | 200 OK |
| `api_postman_recommendations_20250914.png` | GET /api/recommendations | /api/recommendations | 200 OK |

## 📝 Como Adicionar Screenshots

1. **Tire o screenshot** da tela/erro/resultado
2. **Renomeie** seguindo a convenção: `[categoria]_[descrição]_[data].png`
3. **Salve** na pasta apropriada (`bugs/`, `tests/`, `interface/`, `api/`)
4. **Atualize** este README.md adicionando uma linha na tabela correspondente
5. **Referencie** no relatório de bugs ou documentação usando:
   ```markdown
   ![Descrição](screenshots/categoria/nome_do_arquivo.png)
   ```

## 🔗 Referências nos Documentos

### **No Relatório de Bugs:**
```markdown
🔹 Screenshot: ![Bug API ID Inexistente](screenshots/bugs/bug_api_invalid_id_20250914.png)
```

### **No Relatório de Testes:**
```markdown
📸 **Evidência:** ![Teste E2E Sucesso](screenshots/tests/test_e2e_recommendations_20250914.png)
```

### **Na Documentação:**
```markdown
## Interface do Usuário
![Catálogo Desktop](screenshots/interface/interface_catalog_desktop_20250914.png)
```

## 📊 Estatísticas

- **Total de Screenshots:** 9
- **Bugs Documentados:** 3
- **Testes Evidenciados:** 3
- **Interfaces Capturadas:** 3
- **APIs Testadas:** 3

---

**Última atualização:** 14/09/2025