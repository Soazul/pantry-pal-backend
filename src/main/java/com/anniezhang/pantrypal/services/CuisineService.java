package com.anniezhang.pantrypal.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.anniezhang.pantrypal.dtos.CuisineDto;
import com.anniezhang.pantrypal.repositories.CuisineRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CuisineService {
    private final CuisineRepository cuisineRepository;

    public List<CuisineDto> getCuisines() {
        return cuisineRepository.findAll().stream().map(cuisine -> new CuisineDto(cuisine.getName())).collect(Collectors.toList());
    }
}
