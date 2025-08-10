package com.anniezhang.pantrypal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.anniezhang.pantrypal.dtos.PantryItemDto;
import com.anniezhang.pantrypal.entities.PantryItem;

@Mapper (componentModel= "spring")
public interface PantryItemMapper {
    @Mapping(source = "ingredient.ingredientCategory.name", target = "category")
    PantryItemDto toDto(PantryItem pantryItem);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "ingredient", ignore = true)
    @Mapping(target = "user", ignore = true)
    PantryItem toEntity(PantryItemDto pantryItemInfoDto);
}
