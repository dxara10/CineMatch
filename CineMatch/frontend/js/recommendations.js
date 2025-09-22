const API_BASE = 'http://localhost:8080/api';

document.addEventListener('DOMContentLoaded', function() {
    loadRecommendations();
});

async function loadRecommendations() {
    try {
        const response = await fetch(`${API_BASE}/recommendations`);
        
        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText);
        }
        
        const recommendations = await response.json();
        displayRecommendations(recommendations);
        
    } catch (error) {
        showError(error.message);
    }
}

function displayRecommendations(movies) {
    const container = document.getElementById('recommendationsList');
    container.innerHTML = '';
    
    if (movies.length === 0) {
        container.innerHTML = '<p>Nenhuma recomendação disponível no momento.</p>';
        return;
    }
    
    movies.forEach(movie => {
        const movieElement = createRecommendationElement(movie);
        container.appendChild(movieElement);
    });
}

function createRecommendationElement(movie) {
    const article = document.createElement('article');
    article.className = 'movie';
    
    article.innerHTML = `
        <img src="${movie.posterUrl}" alt="${movie.nome}" onerror="this.src='data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMTgwIiBoZWlnaHQ9IjI1MCIgdmlld0JveD0iMCAwIDE4MCAyNTAiIGZpbGw9Im5vbmUiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyI+CjxyZWN0IHdpZHRoPSIxODAiIGhlaWdodD0iMjUwIiBmaWxsPSIjMzMzIi8+Cjx0ZXh0IHg9IjkwIiB5PSIxMjUiIGZpbGw9IiM2NjYiIHRleHQtYW5jaG9yPSJtaWRkbGUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxNCI+SW1hZ2VtPC90ZXh0Pgo8dGV4dCB4PSI5MCIgeT0iMTQ1IiBmaWxsPSIjNjY2IiB0ZXh0LWFuY2hvcj0ibWlkZGxlIiBmb250LWZhbWlseT0iQXJpYWwiIGZvbnQtc2l6ZT0iMTQiPkluZGlzcG9uw612ZWw8L3RleHQ+Cjwvc3ZnPg=='">
        <h3>${movie.nome}</h3>
        <p>${movie.genero} | ${movie.ano}</p>
        <span class="rating">★ ${movie.nota}</span>
    `;
    
    return article;
}

function showError(message) {
    const container = document.getElementById('recommendationsList');
    container.innerHTML = `
        <div class="error-message">
            <p>${message}</p>
            <a href="index.html" class="btn">⬅ Voltar ao Catálogo</a>
        </div>
    `;
}