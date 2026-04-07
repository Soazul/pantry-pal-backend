package com.anniezhang.pantrypal.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.Aisle;
import com.anniezhang.pantrypal.entities.PantryIngredient;

public interface PantryIngredientRepository extends JpaRepository<PantryIngredient, Long> {
    Optional<PantryIngredient> findByNameAndAisle(String name, Aisle aisle);
}
