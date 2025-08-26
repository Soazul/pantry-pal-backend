package com.anniezhang.pantrypal.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.anniezhang.pantrypal.entities.Unit;

public interface UnitRepository extends JpaRepository<Unit, Long>{
    Unit findByName(String name);
    Unit findByDisplayName(String displayName);
    @Query("SELECT u FROM Unit u ORDER BY u.name ASC")
    List<Unit> findAllUnits();
}
