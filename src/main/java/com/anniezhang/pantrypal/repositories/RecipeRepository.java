package com.anniezhang.pantrypal.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.Recipe;
import com.anniezhang.pantrypal.entities.User;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findAllByUser(User user);
}
