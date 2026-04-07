package com.anniezhang.pantrypal.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.Cuisine;

public interface CuisineRepository extends JpaRepository<Cuisine, Long> {
    Cuisine findByName(String name); 
    List<Cuisine> findAllByNameIn(List<String> names);
}
