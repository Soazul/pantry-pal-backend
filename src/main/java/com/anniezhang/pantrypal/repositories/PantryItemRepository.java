package com.anniezhang.pantrypal.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anniezhang.pantrypal.entities.PantryItem;
import com.anniezhang.pantrypal.entities.User;

public interface PantryItemRepository extends JpaRepository<PantryItem, Long> {
    List<PantryItem> findAllByUser(User user);
}
