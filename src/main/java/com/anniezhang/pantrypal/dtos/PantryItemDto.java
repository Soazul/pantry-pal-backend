package com.anniezhang.pantrypal.dtos;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PantryItemDto {
    private Long id;
    private String name;
    private double quantity;
    private String unit;
    private String category;
    private LocalDate expirationDate;
    private String location;
    // maybe pass the ingredientCategoryID for filtering
}
