package com.anuj.fitnessrecommendation.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.anuj.fitnessrecommendation.model.Activity;

@Repository
public interface AcitvityRepository extends JpaRepository<Activity, String>{ 
}
