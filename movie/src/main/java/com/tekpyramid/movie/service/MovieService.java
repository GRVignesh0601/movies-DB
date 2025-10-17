package com.tekpyramid.movie.service;

import com.tekpyramid.movie.entity.Actor;
import com.tekpyramid.movie.entity.Movie;

import java.util.List;

public interface MovieService {
    String save(Movie movieRequest);

    String update(Movie movie,int id);

    String deleteById(int id);

//    String getMovieWithHighImdb();

    List<Movie> getHighestRatedMovies();

    List<Movie> getMovieByLanguage(String language);
}
