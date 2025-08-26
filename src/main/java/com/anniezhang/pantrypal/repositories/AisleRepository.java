package com.anniezhang.pantrypal.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.anniezhang.pantrypal.entities.Aisle;

public interface AisleRepository extends JpaRepository<Aisle, Long>{
    Optional<Aisle> findByName(String name);  
    @Query("SELECT a FROM Aisle a ORDER BY CASE WHEN a.name='Other' THEN 1 ELSE 0 END, a.name ASC")
    List<Aisle> findAllAisles();
}
