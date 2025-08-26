package com.anniezhang.pantrypal.controllers;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anniezhang.pantrypal.dtos.PantryItemDto;
import com.anniezhang.pantrypal.dtos.UserDto;
import com.anniezhang.pantrypal.services.PantryItemService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/pantry")
public class PantryItemController {
    private final PantryItemService pantryItemService;
    // HttpSession store data related to the user across multiple HTTP request
    @GetMapping
    public ResponseEntity<List<PantryItemDto>> getUserPantryItems(HttpSession httpSession) {
        UserDto currentUser = (UserDto) httpSession.getAttribute("user");
        if (currentUser == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        try {
            List<PantryItemDto> pantryItemDtos = pantryItemService.getAllPantryItems(currentUser);
            return ResponseEntity.ok(pantryItemDtos);
        } catch (NoSuchElementException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PostMapping
    public ResponseEntity<PantryItemDto> createPantryItem(@RequestBody PantryItemDto pantryItemDto, HttpSession httpSession) {
        UserDto currentUser = (UserDto) httpSession.getAttribute("user");
        if (currentUser == null) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        try {
            PantryItemDto newPantryItem = pantryItemService.createPantryItem(pantryItemDto, currentUser);
            return ResponseEntity.ok(newPantryItem);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<PantryItemDto> updatePantryItem(@RequestBody PantryItemDto pantryItemDto, @PathVariable Long id) {
        try {
            PantryItemDto updatedPantryItem = pantryItemService.updatePantryItem(id, pantryItemDto);
            return ResponseEntity.ok(updatedPantryItem);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePantryItem(@PathVariable Long id) {
        try {
            pantryItemService.deletePantryItem(id);
            return ResponseEntity.noContent().build();
        } catch(EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
