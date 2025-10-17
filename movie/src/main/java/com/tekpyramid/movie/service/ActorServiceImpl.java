package com.tekpyramid.movie.service;

import com.tekpyramid.movie.entity.Actor;
import com.tekpyramid.movie.entity.Movie;
import com.tekpyramid.movie.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActorServiceImpl implements ActorService{

    private final MovieRepository movieRepository;

    public List<Actor> getActorsByMovieName(String movieName) {
        Movie movie = movieRepository.findByTitle(movieName).get();

        return movie.getActors();
    }
}
