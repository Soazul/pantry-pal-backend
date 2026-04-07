package com.anniezhang.pantrypal.dtos;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecipeDto {
    private Long id;
    private String name;
    private Integer servings;
    private Integer prepTime;
    private Integer cookTime;
    private String timeUnit;
    private List<String> cuisines;
    private List<String> diets;
    private List<RecipeIngredientDto> ingredients;
    private List<String> directions;
    private boolean liked;
}
