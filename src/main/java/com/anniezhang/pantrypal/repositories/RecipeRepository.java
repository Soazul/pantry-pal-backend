package com.anniezhang.pantrypal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.Recipe;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    
}
