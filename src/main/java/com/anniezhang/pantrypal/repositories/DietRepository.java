package com.anniezhang.pantrypal.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.Diet;

public interface DietRepository extends JpaRepository<Diet, Long> {
    Diet findByName(String name);
    List<Diet> findAllByNameIn(List<String> names);
}
