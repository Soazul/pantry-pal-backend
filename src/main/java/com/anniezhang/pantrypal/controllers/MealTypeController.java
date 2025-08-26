package com.anniezhang.pantrypal.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anniezhang.pantrypal.dtos.MealTypeDto;
import com.anniezhang.pantrypal.services.MealTypeService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/mealtypes")
public class MealTypeController {
    private final MealTypeService mealTypeService;

    @GetMapping()
    public ResponseEntity<List<MealTypeDto>> getMealTypes() {
        List<MealTypeDto> mealTypeDtos = mealTypeService.getMealTypes();
        return ResponseEntity.ok(mealTypeDtos);
    }
}
