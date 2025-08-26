package com.anniezhang.pantrypal.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.anniezhang.pantrypal.dtos.UnitDto;
import com.anniezhang.pantrypal.services.UnitService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/units")
public class UnitController {
    private final UnitService unitService;

    @GetMapping()
    public ResponseEntity<List<UnitDto>> getUnits() {
        List<UnitDto> unitDtos = unitService.getUnits();
        return ResponseEntity.ok(unitDtos);
    }
}
