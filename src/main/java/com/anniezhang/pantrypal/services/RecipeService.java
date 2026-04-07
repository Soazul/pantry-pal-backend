package com.anniezhang.pantrypal.services;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.anniezhang.pantrypal.dtos.RecipeDto;
import com.anniezhang.pantrypal.dtos.RecipeIngredientDto;
import com.anniezhang.pantrypal.dtos.UserDto;
import com.anniezhang.pantrypal.entities.Cuisine;
import com.anniezhang.pantrypal.entities.Diet;
import com.anniezhang.pantrypal.entities.Recipe;
import com.anniezhang.pantrypal.entities.RecipeIngredient;
import com.anniezhang.pantrypal.entities.Unit;
import com.anniezhang.pantrypal.entities.User;
import com.anniezhang.pantrypal.mappers.RecipeMapper;
import com.anniezhang.pantrypal.repositories.CuisineRepository;
import com.anniezhang.pantrypal.repositories.DietRepository;
import com.anniezhang.pantrypal.repositories.RecipeRepository;
import com.anniezhang.pantrypal.repositories.UnitRepository;
import com.anniezhang.pantrypal.repositories.UserRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class RecipeService {
    private final RecipeRepository recipeRepository;
    private final UserRepository userRepository;
    private final CuisineRepository cuisineRepository;
    private final DietRepository dietRepository;
    private final UnitRepository unitRepository;
    private final RecipeMapper recipeMapper;

    private List<RecipeIngredient> mapIngredients(Recipe recipe, List<RecipeIngredientDto> ingredientDtos) {
        return ingredientDtos.stream().map(dto -> {
            RecipeIngredient ingredient = recipeMapper.toEntity(dto);
            ingredient.setRecipe(recipe); 
            Unit unit = unitRepository.findByDisplayName(dto.getUnit());
            ingredient.setUnit(unit);
            return ingredient;
        }).collect(Collectors.toList());
    }

    public List<RecipeDto> getUserRecipesById(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new NoSuchElementException("User not found."));
        List<Recipe> recipes = recipeRepository.findAllByUser(user);
        return recipes.stream().map(recipeMapper::toDto).collect(Collectors.toList());
    }

    public RecipeDto createRecipe(RecipeDto recipeDto, UserDto currentUser) {
        User user = userRepository.findById(currentUser.getId()).orElse(null);
        Recipe recipe = recipeMapper.toEntity(recipeDto);
        recipe.setUser(user);
        if (recipeDto.getCuisines() != null) {
            List<Long> cuisines = cuisineRepository.findAllByNameIn(recipeDto.getCuisines()).stream().map(Cuisine::getId).collect(Collectors.toList());
            recipe.setCuisines(cuisines);
        } else {
            recipe.setCuisines(new ArrayList<>());
        }
        if (recipeDto.getDiets() != null) {
            List<Long> diets = dietRepository.findAllByNameIn(recipeDto.getDiets()).stream().map(Diet::getId).collect(Collectors.toList());
            recipe.setDiets(diets);
        } else {
            recipe.setDiets(new ArrayList<>());
        }
        if (recipeDto.getIngredients() == null || recipeDto.getIngredients().isEmpty()) {
            throw new IllegalArgumentException("Ingredients cannot be empty");
        }
        recipe.setIngredients(mapIngredients(recipe, recipeDto.getIngredients()));

        if (recipeDto.getDirections() == null || recipeDto.getDirections().isEmpty()) {
            throw new IllegalArgumentException("Directions cannot be empty");
        }
        recipe.setDirections(recipeDto.getDirections());

        recipeRepository.save(recipe);
        return recipeMapper.toDto(recipe);
    }

    public RecipeDto updateRecipe(Long id, RecipeDto recipeDto) {
        Recipe recipe = recipeRepository.findById(id).orElse(null);
        recipe.setName(recipeDto.getName());
        recipe.setServings(recipeDto.getServings());
        recipe.setPrepTime(recipeDto.getPrepTime());
        recipe.setCookTime(recipeDto.getCookTime());
        recipe.setTimeUnit(recipeDto.getTimeUnit());
        if (recipeDto.getCuisines() != null) {
            List<Long> cuisines = cuisineRepository.findAllByNameIn(recipeDto.getCuisines()).stream().map(Cuisine::getId).collect(Collectors.toList());
            recipe.setCuisines(cuisines);
        } else {
            recipe.setCuisines(new ArrayList<>());
        }
        if (recipeDto.getDiets() != null) {
            List<Long> diets = dietRepository.findAllByNameIn(recipeDto.getDiets()).stream().map(Diet::getId).collect(Collectors.toList());
            recipe.setDiets(diets);
        } else {
            recipe.setDiets(new ArrayList<>());
        }
        if (recipeDto.getIngredients() == null || recipeDto.getIngredients().isEmpty()) {
            throw new IllegalArgumentException("Ingredients cannot be empty");
        }
        recipe.setIngredients(mapIngredients(recipe, recipeDto.getIngredients()));

        if (recipeDto.getDirections() == null || recipeDto.getDirections().isEmpty()) {
            throw new IllegalArgumentException("Directions cannot be empty");
        }
        recipe.setDirections(recipeDto.getDirections());
        recipe.setLiked(recipeDto.isLiked());
        recipeRepository.save(recipe);
        return recipeMapper.toDto(recipe);
    }

    public void deleteRecipe(Long id) {
        Recipe recipe = recipeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        recipeRepository.delete(recipe);
    }

    public RecipeDto likeRecipe(Long id) {
        Recipe recipe = recipeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Recipe not found"));
        recipe.setLiked(!recipe.isLiked());
        recipeRepository.save(recipe);
        return recipeMapper.toDto(recipe);
    }
}
