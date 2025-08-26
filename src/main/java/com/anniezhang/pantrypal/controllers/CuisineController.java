package com.anniezhang.pantrypal.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anniezhang.pantrypal.dtos.CuisineDto;
import com.anniezhang.pantrypal.services.CuisineService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/cuisines")
public class CuisineController {
    private final CuisineService cuisineService;

    @GetMapping()
    public ResponseEntity<List<CuisineDto>> getCuisines() {
        List<CuisineDto> cuisineDtos = cuisineService.getCuisines();
        return ResponseEntity.ok(cuisineDtos);
    }
}
