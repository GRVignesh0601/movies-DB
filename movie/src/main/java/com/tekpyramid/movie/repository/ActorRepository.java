package com.tekpyramid.movie.repository;

import com.tekpyramid.movie.entity.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ActorRepository extends JpaRepository<Actor,Integer> {

    int countMoviesByActorId(Integer actorId);

}
