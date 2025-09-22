==============================
RELATÓRIO DE BUGS - CINEMATCH
==============================

📌 Projeto: CineMatch  
📌 Data: 14/09/2025  
📌 Ambiente: Localhost / API CineMatch  
📌 Responsável: QA  

-------------------------------------------------
BUG 1 - API registra avaliação de ID inexistente
-------------------------------------------------
🔹 Endpoint: POST /api/ratings  
🔹 Severidade: Média  
🔹 Descrição:  
A API aceita avaliações (ratings) para IDs de filmes que não existem no catálogo.  
Isso gera inconsistência nos dados e polui o banco com registros inválidos.  

🔹 Passo a Passo para Reproduzir:  
1. Acesse a rota `POST /api/ratings`.  
2. Envie o body:  
   ```json
   {
     "movieId": 50000,
     "rating": 5
   }
   ```
3. Observe a resposta da API.

🔹 Resultado obtido:
- HTTP 200 OK
- Mensagem: "Avaliação registrada com sucesso"

🔹 Resultado esperado:
- HTTP 400 Bad Request ou 404 Not Found
- Mensagem: "Filme não encontrado"

🔹 Screenshot:
![Bug API ID Inexistente](/home/cortes/Pictures/Screenshots/Screenshot From 2025-09-14 00-32-20.png)

🔹 Impacto:
- Permite entrada de dados inválidos no sistema.
- Afeta diretamente o algoritmo de recomendações e relatórios de avaliação.
- Pode comprometer a confiabilidade da base de dados.

-------------------------------------------------
BUG 2 - Funções da API não carregam body no método HTTP
-------------------------------------------------
🔹 Endpoint: /movies (e endpoints relacionados)  
🔹 Severidade: Crítica  
🔹 Descrição:  
Algumas requisições da API (GET, POST) não exibem corretamente o corpo da requisição e da resposta no Postman/DevTools.
O body aparece vazio ou não é processado conforme esperado.

🔹 Passo a Passo para Reproduzir:
1. Acesse GET /api/movies ou POST /api/ratings.
2. Insira um body JSON válido.
3. Observe no Postman/DevTools:
   - O corpo da requisição não é exibido corretamente.
   - O corpo da resposta aparece inconsistente.

🔹 Screenshot:
![Bug API Body Vazio](/home/cortes/Pictures/Screenshots/Screenshot From 2025-09-14 00-08-27.png)

🔹 Impacto:
- Dificulta o debug e validação das respostas.
- Prejudica a experiência de desenvolvedores e QA.
- Pode causar mau uso da API por clientes que dependem de documentação clara.

-------------------------------------------------
BUG 3 - Não é possível clicar nos filmes para assisti-los
-------------------------------------------------
🔹 Endpoint: /movies (frontend - catálogo de filmes)  
🔹 Severidade: Crítica  
🔹 Descrição:  
Na interface web (catálogo de filmes), os cards exibem informações corretamente, mas não possuem ação de clique.
O usuário não consegue acessar uma página de detalhes nem iniciar a reprodução do filme.

🔹 Passo a Passo para Reproduzir:
1. Abra http://localhost/movies.html.
2. Navegue até o catálogo de filmes.
3. Tente clicar em qualquer card de filme.

🔹 Resultado obtido:
- Nenhuma ação ocorre, os cards não são clicáveis.

🔹 Resultado esperado:
- Redirecionar para uma página de detalhes ou player do filme.

🔹 Screenshot:
![Bug Interface Cards Não Clicáveis](/home/cortes/Pictures/Screenshots/Screenshot From 2025-09-14 17-11-52.png)

🔹 Impacto:
- Bloqueia a principal funcionalidade esperada pelo usuário final: assistir ou explorar mais sobre os filmes.
- Afeta a usabilidade e pode inviabilizar o uso do sistema.
- Criticamente prejudicial em ambiente de produção.

-------------------------------------------------
RESUMO DE SEVERIDADE
-------------------------------------------------
- BUG 1: Médio (afeta dados, mas não bloqueia uso direto da aplicação)
- BUG 2: Crítico (prejudica funcionamento esperado da API e dificulta manutenção)
- BUG 3: Crítico (quebra funcionalidade principal de uso pelo usuário final)

📊 Conclusão:
Os bugs 2 e 3 comprometem diretamente a experiência do usuário e a confiabilidade da API.
É altamente recomendada a correção imediata do BUG 3 (usabilidade) e BUG 2 (consistência da API), seguido da validação do BUG 1 (integridade de dados).