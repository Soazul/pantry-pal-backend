package com.anniezhang.pantrypal.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.anniezhang.pantrypal.dtos.PantryItemDto;
import com.anniezhang.pantrypal.entities.PantryItem;

@Mapper (componentModel= "spring")
public interface PantryItemMapper {
    @Mapping(source = "ingredient.aisle.name", target = "category")
    @Mapping(source = "unit.displayName", target = "unit")
    PantryItemDto toDto(PantryItem pantryItem);

    @Mapping(target = "ingredient", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "unit", ignore = true)
    PantryItem toEntity(PantryItemDto pantryItemInfoDto);
}
