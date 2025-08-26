package com.anniezhang.pantrypal.entities;

import java.time.Duration;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import lombok.Data;

@Entity
@Data
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String description;
    private Duration prepTime;
    private Duration cookTime;
    private int difficult;
    @ManyToMany
    @JoinTable(name = "recipe_ingredient", joinColumns = @JoinColumn(name = "recipe_id"), inverseJoinColumns = @JoinColumn(name = "ingredient_id"))
    private Set<Ingredient> ingredients = new HashSet<>();
    private String instructions;
    @ManyToMany
    @JoinTable(name = "recipe_allergy_restriction", joinColumns = @JoinColumn(name = "recipe_id"), inverseJoinColumns = @JoinColumn(name = "allergy_restriction_id"))
    private Set<AllergyRestriction> allergyRestrictions = new HashSet<>();
    @ManyToMany
    @JoinTable(name = "recipe_diet_restriction", joinColumns = @JoinColumn(name = "recipe_id"), inverseJoinColumns = @JoinColumn(name = "diet_restriction_id"))
    private Set<DietRestriction> dietRestrictions = new HashSet<>();
    @ManyToMany
    @JoinTable(name = "recipe_cuisine", joinColumns = @JoinColumn(name = "recipe_id"), inverseJoinColumns = @JoinColumn(name = "cuisine_id"))
    private Set<Cuisine> cuisines = new HashSet<>();
    @ManyToMany
    @JoinTable(name = "recipe_meal_type", joinColumns = @JoinColumn(name = "recipe_id"), inverseJoinColumns = @JoinColumn(name = "meal_type_id"))
    private Set<MealType> mealTypes  = new HashSet<>();
}
