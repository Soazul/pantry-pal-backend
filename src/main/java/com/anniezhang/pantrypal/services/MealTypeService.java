package com.anniezhang.pantrypal.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.anniezhang.pantrypal.dtos.MealTypeDto;
import com.anniezhang.pantrypal.repositories.MealTypeRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class MealTypeService {
    private final MealTypeRepository mealTypeRepository;

    public List<MealTypeDto> getMealTypes() {
        return mealTypeRepository.findAll().stream().map(mealType -> new MealTypeDto(mealType.getName())).collect(Collectors.toList());
    }
}
