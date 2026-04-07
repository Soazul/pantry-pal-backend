package com.anniezhang.pantrypal.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anniezhang.pantrypal.dtos.DietDto;
import com.anniezhang.pantrypal.services.DietService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/diets")
public class DietController {
    private final DietService dietService;

    @GetMapping()
    public ResponseEntity<List<DietDto>> getDiets() {
        List<DietDto> dietDtos = dietService.getDiets();
        return ResponseEntity.ok(dietDtos);
    }
}
