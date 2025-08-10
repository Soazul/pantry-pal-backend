package com.anniezhang.pantrypal.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.IngredientCategory;

public interface IngredientCategoryRepository extends JpaRepository<IngredientCategory, Long> {

    Optional<IngredientCategory> findByName(String name);
    
}
