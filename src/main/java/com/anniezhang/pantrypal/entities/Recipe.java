package com.anniezhang.pantrypal.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @Column(nullable = false)
    private String name;
    private int servings;
    private int prepTime;
    private int cookTime;
    private String timeUnit;
    @ElementCollection
    @JoinTable(name = "recipe_cuisine", joinColumns = @JoinColumn(name = "recipe_id"))
    @Column(name="cuisine_id")
    private List<Long> cuisines = new ArrayList<>();
    @ElementCollection
    @JoinTable(name = "recipe_diet", joinColumns = @JoinColumn(name = "recipe_id"))
    @Column(name="diet_id")
    private List<Long> diets = new ArrayList<>();
    @OneToMany(mappedBy = "recipe", cascade = CascadeType.ALL)
    private List<RecipeIngredient> ingredients = new ArrayList<>();
    @ElementCollection
    @CollectionTable(name = "recipe_directions", joinColumns = @JoinColumn(name = "recipe_id"))
    @Column(name = "direction", columnDefinition = "TEXT")
    private List<String> directions = new ArrayList<>();
    private boolean liked;
}
