package com.anniezhang.pantrypal.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.Aisle;
import com.anniezhang.pantrypal.entities.Ingredient;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    Optional<Ingredient> findByNameAndAisle(String name, Aisle aisle);
}
