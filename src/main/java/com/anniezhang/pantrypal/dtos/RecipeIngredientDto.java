package com.anniezhang.pantrypal.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecipeIngredientDto {
    private float quantity;
    private String unit;
    private String name;
}
