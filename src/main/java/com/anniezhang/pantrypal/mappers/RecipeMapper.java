package com.anniezhang.pantrypal.mappers;

import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

import com.anniezhang.pantrypal.dtos.RecipeDto;
import com.anniezhang.pantrypal.dtos.RecipeIngredientDto;
import com.anniezhang.pantrypal.entities.Cuisine;
import com.anniezhang.pantrypal.entities.Diet;
import com.anniezhang.pantrypal.entities.Recipe;
import com.anniezhang.pantrypal.entities.RecipeIngredient;
import com.anniezhang.pantrypal.repositories.CuisineRepository;
import com.anniezhang.pantrypal.repositories.DietRepository;

@Mapper(componentModel = "spring")
public abstract class RecipeMapper {

    @Autowired
    protected CuisineRepository cuisineRepository;

    @Autowired
    protected DietRepository dietRepository;

    @Mapping(target = "cuisines", qualifiedByName = "cuisineIdsToNames")
    @Mapping(target = "diets", qualifiedByName = "dietIdsToNames")
    public abstract RecipeDto toDto(Recipe recipe);

    @Mapping(target = "cuisines", ignore = true)
    @Mapping(target = "diets", ignore = true)
    @Mapping(target = "user", ignore = true)
    public abstract Recipe toEntity(RecipeDto recipeDto);

    @Mapping(source = "unit.displayName", target = "unit")
    public abstract RecipeIngredientDto toDto(RecipeIngredient recipeIngredient);

    @Mapping(target = "unit", ignore = true)
    @Mapping(target = "recipe", ignore = true)
    @Mapping(target = "id", ignore = true)
    public abstract RecipeIngredient toEntity(RecipeIngredientDto recipeIngredientDto);

    @Named("cuisineIdsToNames")
    protected List<String> cuisineIdsToNames(List<Long> ids) {
        if (ids == null) return List.of();
        return cuisineRepository.findAllById(ids).stream()
                .map(Cuisine::getName)
                .collect(Collectors.toList());
    }

    @Named("dietIdsToNames")
    protected List<String> dietIdsToNames(List<Long> ids) {
        if (ids == null) return List.of();
        return dietRepository.findAllById(ids).stream()
                .map(Diet::getName)
                .collect(Collectors.toList());
    }
}