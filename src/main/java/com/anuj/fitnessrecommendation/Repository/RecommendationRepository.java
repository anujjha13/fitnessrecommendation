package com.anuj.fitnessrecommendation.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.anuj.fitnessrecommendation.model.Recommendation;
@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, String>{ 
}