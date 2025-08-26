package com.anniezhang.pantrypal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.DietRestriction;

public interface DietRestrictionRepository extends JpaRepository<DietRestriction, Long> {
    DietRestriction findByName(String name);
}
