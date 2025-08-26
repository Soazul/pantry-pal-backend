package com.anniezhang.pantrypal.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.anniezhang.pantrypal.dtos.UnitDto;
import com.anniezhang.pantrypal.repositories.UnitRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UnitService {
    private UnitRepository unitRepository;

    public List<UnitDto> getUnits() {
        return unitRepository.findAllUnits().stream().map(unit -> new UnitDto(unit.getName(), unit.getDisplayName())).collect(Collectors.toList());
    }
}
