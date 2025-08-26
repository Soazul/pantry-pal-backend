package com.anniezhang.pantrypal.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anniezhang.pantrypal.dtos.AisleDto;
import com.anniezhang.pantrypal.services.AisleService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/aisles")
public class AisleController {
    private final AisleService aisleService;

    @GetMapping()
    public ResponseEntity<List<AisleDto>> getAisles() {
        List<AisleDto> aisleDtos = aisleService.getAisles();
        return ResponseEntity.ok(aisleDtos);
    }
}
