package com.anniezhang.pantrypal.services;

import com.anniezhang.pantrypal.repositories.IngredientCategoryRepository;
import com.anniezhang.pantrypal.repositories.IngredientRepository;
import com.anniezhang.pantrypal.repositories.PantryItemRepository;
import com.anniezhang.pantrypal.repositories.UserRepository;

import lombok.AllArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.anniezhang.pantrypal.Unit;
import com.anniezhang.pantrypal.dtos.PantryItemDto;
import com.anniezhang.pantrypal.dtos.UserDto;
import com.anniezhang.pantrypal.entities.Ingredient;
import com.anniezhang.pantrypal.entities.IngredientCategory;
import com.anniezhang.pantrypal.entities.PantryItem;
import com.anniezhang.pantrypal.entities.User;
import com.anniezhang.pantrypal.mappers.PantryItemMapper;

@Service
@AllArgsConstructor
public class PantryItemService {
    private final PantryItemRepository pantryItemRepository;
    private final UserRepository userRepository;
    private final PantryItemMapper pantryItemMapper;
    private final IngredientCategoryRepository ingredientCategoryRepository;
    private final IngredientRepository ingredientRepository;


    private Ingredient findOrCreateIngredient(String name, IngredientCategory category) {
        return ingredientRepository.findByNameAndIngredientCategory(name, category).orElseGet(() -> {
            Ingredient newIngredient = new Ingredient();
            newIngredient.setName(name);
            newIngredient.setIngredientCategory(category);
            return ingredientRepository.save(newIngredient);
        });
    }

    public ResponseEntity<List<PantryItemDto>> getAllPantryItems(UserDto currentUser) {
        User user = userRepository.findByUsername(currentUser.getUsername());
        List<PantryItem> pantryItems = pantryItemRepository.findAllByUser(user);
        List<PantryItemDto> pantryItemDto = pantryItems.stream().map(pantryItemMapper::toDto).collect(Collectors.toList());
        return ResponseEntity.ok(pantryItemDto);
    }

    public ResponseEntity<PantryItemDto> createPantryItem(PantryItemDto pantryItemDto, UserDto currentUser) { 
        User user = userRepository.findById(currentUser.getId()).orElse(null);        
        IngredientCategory category = ingredientCategoryRepository.findByName(pantryItemDto.getCategory()).orElse(null);
        if (category == null) return ResponseEntity.notFound().build();
        Ingredient ingredient = findOrCreateIngredient(pantryItemDto.getName(), category);
        PantryItem pantryItem = pantryItemMapper.toEntity(pantryItemDto);
        System.out.println(ingredient.getName() + ingredient.getIngredientCategory());
        pantryItem.setIngredient(ingredient);
        pantryItem.setUser(user);
        pantryItemRepository.save(pantryItem);
        PantryItemDto savedPantry = pantryItemMapper.toDto(pantryItem);
        return ResponseEntity.ok(savedPantry);
    }

    public ResponseEntity<PantryItemDto> updatePantryItem(Long id, PantryItemDto pantryItemDto) {
        PantryItem pantryItem = pantryItemRepository.findById(id).orElse(null);
        if(pantryItem == null) return ResponseEntity.notFound().build();
        pantryItem.setName(pantryItemDto.getName());
        pantryItem.setQuantity(pantryItemDto.getQuantity());
        pantryItem.setUnit(Unit.valueOf(pantryItemDto.getUnit()));
        pantryItem.setExpirationDate(pantryItemDto.getExpirationDate());
        pantryItem.setLocation(pantryItemDto.getLocation());

        IngredientCategory category = ingredientCategoryRepository.findByName(pantryItemDto.getCategory()).orElse(null);
        if (category == null) return ResponseEntity.notFound().build();
        Ingredient ingredient = findOrCreateIngredient(pantryItemDto.getName(), category);
        pantryItem.setIngredient(ingredient);
        pantryItemRepository.save(pantryItem);
        PantryItemDto updateDto = pantryItemMapper.toDto(pantryItem);
        return ResponseEntity.ok(updateDto);
    }

    public ResponseEntity<Void> deletePantryItem(Long id) {
        PantryItem pantryItem = pantryItemRepository.findById(id).orElse(null);
        if(pantryItem == null) return ResponseEntity.notFound().build();
        pantryItemRepository.delete(pantryItem);
        return ResponseEntity.noContent().build();
    }
}
