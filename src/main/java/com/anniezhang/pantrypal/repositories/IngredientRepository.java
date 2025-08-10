package com.anniezhang.pantrypal.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.Ingredient;
import com.anniezhang.pantrypal.entities.IngredientCategory;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {

    Optional<Ingredient> findByNameAndIngredientCategory(String name, IngredientCategory ingredientCategory);

}
