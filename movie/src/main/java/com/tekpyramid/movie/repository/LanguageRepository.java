package com.tekpyramid.movie.repository;

import com.tekpyramid.movie.entity.Language;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LanguageRepository extends JpaRepository<Language,Integer> {
    Optional<Language> findByName(String name);
}
