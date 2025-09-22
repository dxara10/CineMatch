const API_BASE = 'http://localhost:8080/api';

let allMovies = [];
let currentMovies = [];

document.addEventListener('DOMContentLoaded', function() {
    loadMovies();
    loadGenres();
    loadYears();
    updateRatingsCount();
});

async function loadMovies() {
    try {
        const response = await fetch(`${API_BASE}/movies`);
        if (!response.ok) throw new Error('Erro ao carregar filmes');
        
        allMovies = await response.json();
        currentMovies = allMovies;
        displayMovies(currentMovies);
    } catch (error) {
        showError('Erro ao carregar catálogo de filmes');
        console.error(error);
    }
}

async function loadGenres() {
    try {
        const response = await fetch(`${API_BASE}/movies/genres`);
        const genres = await response.json();
        
        const select = document.getElementById('genreFilter');
        genres.forEach(genre => {
            const option = document.createElement('option');
            option.value = genre;
            option.textContent = genre;
            select.appendChild(option);
        });
    } catch (error) {
        console.error('Erro ao carregar gêneros:', error);
    }
}

async function loadYears() {
    try {
        const response = await fetch(`${API_BASE}/movies/years`);
        const years = await response.json();
        
        const select = document.getElementById('yearFilter');
        years.forEach(year => {
            const option = document.createElement('option');
            option.value = year;
            option.textContent = year;
            select.appendChild(option);
        });
    } catch (error) {
        console.error('Erro ao carregar anos:', error);
    }
}

function displayMovies(movies) {
    const container = document.getElementById('movieList');
    container.innerHTML = '';
    
    movies.forEach(movie => {
        const movieElement = createMovieElement(movie);
        container.appendChild(movieElement);
    });
}

function createMovieElement(movie) {
    const article = document.createElement('article');
    article.className = 'movie';
    
    article.innerHTML = `
        <img src="${movie.posterUrl}" alt="${movie.nome}" onerror="this.src='data:image/svg+xml;base64,PHN2ZyB3aWR0aD0iMTgwIiBoZWlnaHQ9IjI1MCIgdmlld0JveD0iMCAwIDE4MCAyNTAiIGZpbGw9Im5vbmUiIHhtbG5zPSJodHRwOi8vd3d3LnczLm9yZy8yMDAwL3N2ZyI+CjxyZWN0IHdpZHRoPSIxODAiIGhlaWdodD0iMjUwIiBmaWxsPSIjMzMzIi8+Cjx0ZXh0IHg9IjkwIiB5PSIxMjUiIGZpbGw9IiM2NjYiIHRleHQtYW5jaG9yPSJtaWRkbGUiIGZvbnQtZmFtaWx5PSJBcmlhbCIgZm9udC1zaXplPSIxNCI+SW1hZ2VtPC90ZXh0Pgo8dGV4dCB4PSI5MCIgeT0iMTQ1IiBmaWxsPSIjNjY2IiB0ZXh0LWFuY2hvcj0ibWlkZGxlIiBmb250LWZhbWlseT0iQXJpYWwiIGZvbnQtc2l6ZT0iMTQiPkluZGlzcG9uw612ZWw8L3RleHQ+Cjwvc3ZnPg=='">
        <h3>${movie.nome}</h3>
        <p>${movie.genero} | ${movie.ano}</p>
        <span class="rating">★ ${movie.nota}</span>
        <div class="user-rating">
            <div class="star-rating" data-movie-id="${movie.id}">
                ${createStarRating(movie.userRating)}
            </div>
        </div>
    `;
    
    return article;
}

function createStarRating(currentRating) {
    let stars = '';
    for (let i = 1; i <= 5; i++) {
        const active = currentRating && i <= currentRating ? 'active' : '';
        stars += `<span class="star ${active}" data-rating="${i}" onclick="rateMovie(event)">★</span>`;
    }
    return stars;
}

async function rateMovie(event) {
    const star = event.target;
    const rating = parseInt(star.dataset.rating);
    const movieId = parseInt(star.parentElement.dataset.movieId);
    
    try {
        const response = await fetch(`${API_BASE}/ratings`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                movieId: movieId,
                rating: rating
            })
        });
        
        if (!response.ok) throw new Error('Erro ao avaliar filme');
        
        updateStarDisplay(star.parentElement, rating);
        updateRatingsCount();
        showSuccess('Avaliação registrada com sucesso!');
        
    } catch (error) {
        showError('Erro ao registrar avaliação');
        console.error(error);
    }
}

function updateStarDisplay(container, rating) {
    const stars = container.querySelectorAll('.star');
    stars.forEach((star, index) => {
        if (index < rating) {
            star.classList.add('active');
        } else {
            star.classList.remove('active');
        }
    });
}

async function updateRatingsCount() {
    try {
        const response = await fetch(`${API_BASE}/ratings/count`);
        const count = await response.json();
        document.getElementById('count').textContent = count;
    } catch (error) {
        console.error('Erro ao atualizar contador:', error);
    }
}

async function searchMovies() {
    const title = document.getElementById('searchTitle').value;
    const genre = document.getElementById('genreFilter').value;
    const year = document.getElementById('yearFilter').value;
    
    try {
        const params = new URLSearchParams();
        if (title) params.append('nome', title);
        if (genre) params.append('genero', genre);
        if (year) params.append('ano', year);
        
        const response = await fetch(`${API_BASE}/movies/search?${params}`);
        if (!response.ok) throw new Error('Erro na busca');
        
        const movies = await response.json();
        displayMovies(movies);
        
    } catch (error) {
        showError('Erro ao buscar filmes');
        console.error(error);
    }
}

async function clearRatings() {
    if (!confirm('Tem certeza que deseja remover todas as avaliações?')) return;
    
    try {
        const response = await fetch(`${API_BASE}/ratings`, {
            method: 'DELETE'
        });
        
        if (!response.ok) throw new Error('Erro ao limpar avaliações');
        
        loadMovies();
        updateRatingsCount();
        showSuccess('Todas as avaliações foram removidas!');
        
    } catch (error) {
        showError('Erro ao limpar avaliações');
        console.error(error);
    }
}

async function getRecommendations() {
    try {
        const response = await fetch(`${API_BASE}/recommendations`);
        
        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText);
        }
        
        window.location.href = 'recomendacoes.html';
        
    } catch (error) {
        showError(error.message);
    }
}

function showError(message) {
    const existing = document.querySelector('.error-message');
    if (existing) existing.remove();
    
    const errorDiv = document.createElement('div');
    errorDiv.className = 'error-message';
    errorDiv.textContent = message;
    
    document.querySelector('.container').insertBefore(errorDiv, document.querySelector('.filters'));
    
    setTimeout(() => errorDiv.remove(), 5000);
}

function showSuccess(message) {
    const existing = document.querySelector('.success-message');
    if (existing) existing.remove();
    
    const successDiv = document.createElement('div');
    successDiv.className = 'success-message';
    successDiv.textContent = message;
    
    document.querySelector('.container').insertBefore(successDiv, document.querySelector('.filters'));
    
    setTimeout(() => successDiv.remove(), 3000);
}