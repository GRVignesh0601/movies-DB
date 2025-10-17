package com.tekpyramid.movie.service;

import com.tekpyramid.movie.Dto.MovieDto;
import com.tekpyramid.movie.entity.Actor;
import com.tekpyramid.movie.entity.Financial;
import com.tekpyramid.movie.entity.Language;
import com.tekpyramid.movie.entity.Movie;
import com.tekpyramid.movie.repository.ActorRepository;
import com.tekpyramid.movie.repository.FinancialRepository;
import com.tekpyramid.movie.repository.LanguageRepository;
import com.tekpyramid.movie.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {
    private final MovieRepository movieRepository;
    private final LanguageRepository languageRepository;
    private final ActorRepository actorRepository;
    private final FinancialRepository financialRepository;

    @Override
    public String save(Movie movie) {

        Language inputLanguage = movie.getLanguage();

        Optional<Language> existingLang = languageRepository.findByName(inputLanguage.getName());
        if (existingLang.isPresent()) {

            movie.setLanguage(existingLang.get());
        }

        Financial financial = movie.getFinancial();
        financial.setMovie(movie);

        List<Actor> actors = movie.getActors();

        for (Actor actor : actors) {
            List<Movie> moviesList = actor.getMovies();
            if (moviesList != null) {
                moviesList.add(movie);
            } else {
                actor.setMovies(new ArrayList<>(List.of(movie)));
            }
            actor.setMovies(moviesList);
        }

        int movieId = movieRepository.save(movie).getMovieId();

        return "Movie saved successfully!" + movieId;
    }

    @Override
    public String update(Movie movie, int id) {
        Movie existingMovie = movieRepository.findById(id).get();


        existingMovie.setTitle(movie.getTitle());
        existingMovie.setIndustry(movie.getIndustry());
        existingMovie.setReleaseYear(movie.getReleaseYear());
        existingMovie.setImdbRating(movie.getImdbRating());
        existingMovie.setStudio(movie.getStudio());


        movieRepository.save(existingMovie);

        return "Movie updated successfully! ID: " + existingMovie.getMovieId();
    }

    @Override
    public String deleteById(int id) {
        Optional<Movie> optionalMovie = movieRepository.findById(id);

        if (optionalMovie.isEmpty()) {
            throw new RuntimeException("Movie doesn't exist with id: " + id);
        }

        Movie movie = optionalMovie.get();


        if (movie.getFinancial() != null) {
            financialRepository.delete(movie.getFinancial());
            movie.setFinancial(null);
        }


        List<Actor> actors = movie.getActors();


        if (actors != null) {
            for (Actor actor : actors) {
                actor.getMovies().remove(movie);
                actorRepository.save(actor);
            }
        }


        movie.setActors(null);
        movieRepository.delete(movie);



        return "Movie and financial details deleted successfully! ID: " + id;
    }


    @Override
    public List<Movie> getHighestRatedMovies() {
        return movieRepository.findMoviesWithHighestRating();
    }

    @Override
    public List<Movie> getMovieByLanguage(String language) {
        return movieRepository.fetchMovieByLanguage(language);
    }


    public List<Object[]> getMoviesByRating(double min,double max) {
        return movieRepository.fetchBetweenImdbRating(min, max);
    }

    public List<Object[]> getMovieNameAndBudget() {
        return movieRepository.fetchMovieNameAndBudget();
    }
}






