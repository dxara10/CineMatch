package com.cinematch.config;

import com.cinematch.model.Movie;
import com.cinematch.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private MovieRepository movieRepository;

    @Override
    public void run(String... args) throws Exception {
        if (movieRepository.count() == 0) {
            initializeMovies();
        }
    }

    private void initializeMovies() {
        movieRepository.save(new Movie(1L, "A Origem", "Ficção Científica", 2010, 4.8, "https://image.tmdb.org/t/p/w300/9gk7adHYeDvHkCSEqAvQNLV5Uge.jpg"));
        movieRepository.save(new Movie(2L, "Matrix", "Ficção Científica", 1999, 4.7, "https://image.tmdb.org/t/p/w300/f89U3ADr1oiB1s9GkdPOEpXUk5H.jpg"));
        movieRepository.save(new Movie(3L, "Blade Runner 2049", "Ficção Científica", 2017, 4.3, "https://image.tmdb.org/t/p/w300/gajva2L0rPYkEWjzgFlBXCAVBE5.jpg"));
        movieRepository.save(new Movie(4L, "Interestelar", "Ficção Científica", 2014, 4.6, "https://image.tmdb.org/t/p/w300/rAiYTfKGqDCRIIqo664sY9XZIvQ.jpg"));
        movieRepository.save(new Movie(5L, "A Chegada", "Ficção Científica", 2016, 4.2, "https://image.tmdb.org/t/p/w300/yIksMUKrUibHHVkkcEDRZs83sSt.jpg"));
        movieRepository.save(new Movie(6L, "Ex Machina: Instinto Artificial", "Ficção Científica", 2015, 4.1, "https://image.tmdb.org/t/p/w300/btTdmkgIvOi0FFip1sPuZI2oQG6.jpg"));
        movieRepository.save(new Movie(7L, "O Poderoso Chefão", "Drama", 1972, 5.0, "https://image.tmdb.org/t/p/w300/3bhkrj58Vtu7enYsRolD1fZdja1.jpg"));
        movieRepository.save(new Movie(8L, "A Lista de Schindler", "Drama", 1993, 4.9, "https://image.tmdb.org/t/p/w300/sF1U4EUQS8YHUYjNl3pMGNIQyr0.jpg"));
        movieRepository.save(new Movie(9L, "Forrest Gump: O Contador de Histórias", "Drama", 1994, 4.5, "https://image.tmdb.org/t/p/w300/saHP97rTPS5eLmrLQEcANmKrsFl.jpg"));
        movieRepository.save(new Movie(10L, "Um Sonho de Liberdade", "Drama", 1994, 4.9, "https://image.tmdb.org/t/p/w300/q6y0Go1tsGEsmtFryDOJo3dEmqu.jpg"));
        movieRepository.save(new Movie(11L, "Clube da Luta", "Drama", 1999, 4.4, "https://image.tmdb.org/t/p/w300/pB8BM7pdSp6B6Ih7QZ4DrQ3PmJK.jpg"));
        movieRepository.save(new Movie(12L, "Parasita", "Drama", 2019, 4.8, "https://image.tmdb.org/t/p/w300/7IiTTgloJzvGI1TAYymCfbfl3vT.jpg"));
        movieRepository.save(new Movie(13L, "Batman: O Cavaleiro das Trevas", "Ação", 2008, 4.9, "https://image.tmdb.org/t/p/w300/qJ2tW6WMUDux911r6m7haRef0WH.jpg"));
        movieRepository.save(new Movie(14L, "Mad Max: Estrada da Fúria", "Ação", 2015, 4.5, "https://image.tmdb.org/t/p/w300/hA2ple9q4qnwxp3hKVNhroipsir.jpg"));
        movieRepository.save(new Movie(15L, "John Wick: De Volta ao Jogo", "Ação", 2014, 4.1, "https://image.tmdb.org/t/p/w300/fZPSd91yGE9fCcCe6OoQr6E3Bev.jpg"));
        movieRepository.save(new Movie(16L, "Duro de Matar", "Ação", 1988, 4.3, "https://image.tmdb.org/t/p/w300/yFihWxQcmqcaBR31QM6Y8gT6aYV.jpg"));
        movieRepository.save(new Movie(17L, "Gladiador", "Ação", 2000, 4.4, "https://image.tmdb.org/t/p/w300/ty8TGRuvJLPUmAR1H1nRIsgwvim.jpg"));
        movieRepository.save(new Movie(18L, "Os Vingadores", "Ação", 2012, 4.2, "https://image.tmdb.org/t/p/w300/RYMX2wcKCBAr24UyPD7xwmjaTn.jpg"));
        movieRepository.save(new Movie(19L, "Corra!", "Terror", 2017, 4.3, "https://image.tmdb.org/t/p/w300/rkAkxQHaQzoTpYln0k8Y4xSCPRM.jpg"));
        movieRepository.save(new Movie(20L, "Um Lugar Silencioso", "Terror", 2018, 4.0, "https://image.tmdb.org/t/p/w300/WicCF7lnDAqpxqe2MpkHQ2wJYIv.jpg"));
        movieRepository.save(new Movie(21L, "Invocação do Mal", "Terror", 2013, 4.1, "https://image.tmdb.org/t/p/w300/wVYREutTvI2tmxr6ujrHT704wGF.jpg"));
        movieRepository.save(new Movie(22L, "Hereditário", "Terror", 2018, 4.0, "https://image.tmdb.org/t/p/w300/p81a0FTAqcEQGOuPiicOYXskzJ2.jpg"));
        movieRepository.save(new Movie(23L, "It: A Coisa", "Terror", 2017, 4.2, "https://image.tmdb.org/t/p/w300/9E2y5Q7WlCVNEhP5GiVTjhEhx1o.jpg"));
        movieRepository.save(new Movie(24L, "O Babadook", "Terror", 2014, 4.1, "https://image.tmdb.org/t/p/w300/lbctonEnewCYZ4FYoTZhs8cidAl.jpg"));
        movieRepository.save(new Movie(25L, "Toy Story", "Animação", 1995, 4.5, "https://image.tmdb.org/t/p/w300/uXDfjJbdP4ijW5hWSBrPrlKpxab.jpg"));
        movieRepository.save(new Movie(26L, "A Viagem de Chihiro", "Animação", 2001, 4.8, "https://image.tmdb.org/t/p/w300/39wmItIWsg5sZMyRUHLkWBcuVCM.jpg"));
        movieRepository.save(new Movie(27L, "Procurando Nemo", "Animação", 2003, 4.4, "https://image.tmdb.org/t/p/w300/eHuGQ10FUzK1mdOY69wF5pGgEf5.jpg"));
        movieRepository.save(new Movie(28L, "O Rei Leão", "Animação", 1994, 4.7, "https://image.tmdb.org/t/p/w300/sKCr78MXSLixwmZ8DyJLrpMsd15.jpg"));
        movieRepository.save(new Movie(29L, "Up: Altas Aventuras", "Animação", 2009, 4.6, "https://image.tmdb.org/t/p/w300/vpbaStTMt8qqXaEgnOR3Es2MNcb.jpg"));
        movieRepository.save(new Movie(30L, "Viva: A Vida é uma Festa", "Animação", 2017, 4.5, "https://image.tmdb.org/t/p/w300/gGEsBPAijhVUFoiNpgZXqRVWJt2.jpg"));
    }
}