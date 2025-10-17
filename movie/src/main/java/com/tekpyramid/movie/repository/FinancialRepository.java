package com.tekpyramid.movie.repository;

import com.tekpyramid.movie.entity.Financial;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FinancialRepository extends JpaRepository<Financial,Integer> {
}
