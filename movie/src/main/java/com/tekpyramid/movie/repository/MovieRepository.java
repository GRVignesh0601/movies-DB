package com.tekpyramid.movie.repository;

import com.tekpyramid.movie.Dto.MovieDto;
import com.tekpyramid.movie.entity.Actor;
import com.tekpyramid.movie.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie,Integer> {
    Optional<Movie> findByTitle(String title);

    @Query("select m from Movie m where m.imdbRating = (select max(m2.imdbRating) from Movie m2)")
    List<Movie> findMoviesWithHighestRating();

    @Query("Select m.title, m.imdbRating from Movie m where m.imdbRating between :min and :max")
    List<Object[]> fetchBetweenImdbRating(@Param("min") double min,@Param("max") double max);

    @Query("select m.title, f.budget from Movie m join m.financial f where f.budget>1000000")
    List<Object[]> fetchMovieNameAndBudget();

    @Query("select m from Movie m where m.language.name = :lang")
    List<Movie> fetchMovieByLanguage(@Param("lang") String language);
}
