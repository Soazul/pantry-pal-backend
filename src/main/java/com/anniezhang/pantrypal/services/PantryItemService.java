package com.anniezhang.pantrypal.services;

import com.anniezhang.pantrypal.repositories.AisleRepository;
import com.anniezhang.pantrypal.repositories.PantryIngredientRepository;
import com.anniezhang.pantrypal.repositories.PantryItemRepository;
import com.anniezhang.pantrypal.repositories.UnitRepository;
import com.anniezhang.pantrypal.repositories.UserRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.anniezhang.pantrypal.dtos.PantryItemDto;
import com.anniezhang.pantrypal.dtos.UserDto;
import com.anniezhang.pantrypal.entities.Aisle;
import com.anniezhang.pantrypal.entities.PantryIngredient;
import com.anniezhang.pantrypal.entities.PantryItem;
import com.anniezhang.pantrypal.entities.Unit;
import com.anniezhang.pantrypal.entities.User;
import com.anniezhang.pantrypal.mappers.PantryItemMapper;

@Service
@AllArgsConstructor
public class PantryItemService {
    private final PantryItemRepository pantryItemRepository;
    private final UserRepository userRepository;
    private final PantryItemMapper pantryItemMapper;
    private final AisleRepository aisleRepository;
    private final PantryIngredientRepository ingredientRepository;
    private final UnitRepository unitRepository;

    private PantryIngredient findOrCreateIngredient(String name, Aisle aisle) {
        return ingredientRepository.findByNameAndAisle(name, aisle).orElseGet(() -> {
            PantryIngredient newIngredient = new PantryIngredient();
            newIngredient.setName(name);
            newIngredient.setAisle(aisle);
            return ingredientRepository.save(newIngredient);
        });
    }

    public List<PantryItemDto> getAllPantryItems(UserDto currentUser) {
        User user = userRepository.findByUsername(currentUser.getUsername()).orElseThrow(() -> new NoSuchElementException("User not found."));
        List<PantryItem> pantryItems = pantryItemRepository.findAllByUser(user);
        return pantryItems.stream().map(pantryItemMapper::toDto).collect(Collectors.toList());
    }

    public PantryItemDto createPantryItem(PantryItemDto pantryItemDto, UserDto currentUser) { 
        float quantity = Float.parseFloat(pantryItemDto.getQuantity());
        if (pantryItemDto.getName() == null ||  pantryItemDto.getName().isBlank() || quantity <= 0.0f || pantryItemDto.getUnit() == null) throw new IllegalArgumentException("Fields must not be empty.");
        User user = userRepository.findById(currentUser.getId()).orElse(null);        
        Aisle aisle = aisleRepository.findByName(pantryItemDto.getCategory()).orElseThrow (() -> new IllegalArgumentException("Fields must not be empty"));
        PantryIngredient ingredient = findOrCreateIngredient(pantryItemDto.getName(), aisle);
        PantryItem pantryItem = pantryItemMapper.toEntity(pantryItemDto);
        pantryItem.setQuantity(quantity);
        Unit unit = unitRepository.findByDisplayName(pantryItemDto.getUnit());
        pantryItem.setUnit(unit);
        pantryItem.setIngredient(ingredient);
        pantryItem.setUser(user);
        pantryItemRepository.save(pantryItem);
        return pantryItemMapper.toDto(pantryItem);
    }

    public PantryItemDto updatePantryItem(Long id, PantryItemDto pantryItemDto) {
        float quantity = Float.parseFloat(pantryItemDto.getQuantity());
        if (pantryItemDto.getName() == null ||  pantryItemDto.getName().isBlank() || quantity <= 0.0f || pantryItemDto.getUnit() == null || pantryItemDto.getCategory() == null) throw new IllegalArgumentException("Fields must not be empty.");
        PantryItem pantryItem = pantryItemRepository.findById(id).orElse(null);
        pantryItem.setName(pantryItemDto.getName());
        pantryItem.setQuantity(quantity);
        Unit unit = unitRepository.findByDisplayName(pantryItemDto.getUnit());
        pantryItem.setUnit(unit);
        pantryItem.setExpirationDate(pantryItemDto.getExpirationDate());
        pantryItem.setLocation(pantryItemDto.getLocation());
        Aisle aisle = aisleRepository.findByName(pantryItemDto.getCategory()).orElseThrow (() -> new IllegalArgumentException("Fields must not be empty"));
        PantryIngredient ingredient = findOrCreateIngredient(pantryItemDto.getName(), aisle);
        pantryItem.setIngredient(ingredient);
        pantryItemRepository.save(pantryItem);
        return pantryItemMapper.toDto(pantryItem);
    }

    public void deletePantryItem(Long id) {
        PantryItem pantryItem = pantryItemRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        pantryItemRepository.delete(pantryItem);
    }
}
