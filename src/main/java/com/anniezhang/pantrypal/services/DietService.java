package com.anniezhang.pantrypal.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.anniezhang.pantrypal.dtos.DietDto;
import com.anniezhang.pantrypal.repositories.DietRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DietService {
    private final DietRepository dietRepository;

     public List<DietDto> getDiets() {
        return dietRepository.findAll().stream().map(diet -> new DietDto(diet.getName())).collect(Collectors.toList());
    }
}
