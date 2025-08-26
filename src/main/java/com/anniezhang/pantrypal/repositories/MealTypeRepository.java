package com.anniezhang.pantrypal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.MealType;

public interface MealTypeRepository extends JpaRepository<MealType, Long> {
    MealType findByName(String name);
}
