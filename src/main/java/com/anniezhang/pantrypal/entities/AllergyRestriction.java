package com.anniezhang.pantrypal.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Entity
@Data
public class AllergyRestriction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    // mappedBy shows that this side is the inverse of the relationship and Recipe owns this
    @ManyToMany(mappedBy = "allergyRestrictions")
    private Set<Recipe> recipes = new HashSet<>();
}
