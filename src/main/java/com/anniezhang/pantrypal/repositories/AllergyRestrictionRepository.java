package com.anniezhang.pantrypal.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.AllergyRestriction;

public interface AllergyRestrictionRepository extends JpaRepository<AllergyRestriction, Long> {
    AllergyRestriction findByName(String name);
}
