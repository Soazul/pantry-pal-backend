package com.anniezhang.pantrypal.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.anniezhang.pantrypal.dtos.AisleDto;
import com.anniezhang.pantrypal.repositories.AisleRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AisleService {
    private final AisleRepository aisleRepository;

    public List<AisleDto> getAisles() {
        return aisleRepository.findAllAisles().stream().map(aisle -> new AisleDto(aisle.getName())).collect(Collectors.toList());
    }
}
