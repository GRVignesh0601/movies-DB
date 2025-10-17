package com.tekpyramid.movie.controller;

import com.tekpyramid.movie.Dto.MovieDto;
import com.tekpyramid.movie.entity.Actor;
import com.tekpyramid.movie.entity.Movie;
import com.tekpyramid.movie.response.SuccessResponse;
import com.tekpyramid.movie.service.MovieService;
import com.tekpyramid.movie.service.MovieServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app/movie")
public class MovieController {

    @Autowired
    private MovieServiceImpl movieService;


//    @RequestMapping("/")
//    public String request() {
//        return "<h1>Hello World";
//
//
//    }

    @PostMapping("/save")
    public ResponseEntity<SuccessResponse> saveMovie(@RequestBody Movie movie) {
        String resultMessage = movieService.save(movie);

        SuccessResponse response = new SuccessResponse();
        response.setMessage(resultMessage);
        response.setError(false);
        response.setHttpStatus(HttpStatus.CREATED);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SuccessResponse> updateMovie(@RequestBody Movie movie,@PathVariable("id") int id) {
        String resultMessage = movieService.update(movie,id);

        SuccessResponse response = new SuccessResponse();
        response.setMessage(resultMessage);
        response.setError(false);
        response.setHttpStatus(HttpStatus.ACCEPTED);

        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteMovie(@PathVariable int id) {
        String message = movieService.deleteById(id);
        return ResponseEntity.ok(message);
    }


    @GetMapping("/high-imdb")
    public ResponseEntity<List<Movie>> movieHighImdbRating() {

        List<Movie> movies = movieService.getHighestRatedMovies();
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/rating-between/{min}/{max}")
    public ResponseEntity<List<Object[]>> fetchBetImdb(@PathVariable("min") double min,@PathVariable("max") double max){
        List<Object[]> moviesByRating = movieService.getMoviesByRating(min, max);

        return ResponseEntity.ok(moviesByRating);
    }

    @GetMapping("/name-budget")
    public ResponseEntity<List<Object[]>> getMovieNameAndBudget() {
        return ResponseEntity.ok(movieService.getMovieNameAndBudget());
    }

    @GetMapping("/movie-by-language/{language}")
    public ResponseEntity<List<Movie>> fetchMovieByLanguage(@PathVariable("language") String language){
        List<Movie>movie=movieService.getMovieByLanguage(language);
        return ResponseEntity.ok(movie);
    }
}
