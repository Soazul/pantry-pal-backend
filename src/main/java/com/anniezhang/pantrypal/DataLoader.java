package com.anniezhang.pantrypal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.anniezhang.pantrypal.entities.Aisle;
import com.anniezhang.pantrypal.entities.AllergyRestriction;
import com.anniezhang.pantrypal.entities.Cuisine;
import com.anniezhang.pantrypal.entities.DietRestriction;
import com.anniezhang.pantrypal.entities.IngredientCategory;
import com.anniezhang.pantrypal.entities.MealType;
import com.anniezhang.pantrypal.entities.Unit;
import com.anniezhang.pantrypal.repositories.AisleRepository;
import com.anniezhang.pantrypal.repositories.AllergyRestrictionRepository;
import com.anniezhang.pantrypal.repositories.CuisineRepository;
import com.anniezhang.pantrypal.repositories.DietRestrictionRepository;
import com.anniezhang.pantrypal.repositories.IngredientCategoryRepository;
import com.anniezhang.pantrypal.repositories.MealTypeRepository;
import com.anniezhang.pantrypal.repositories.UnitRepository;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class DataLoader {
    private final UnitRepository unitRepository;
    private final IngredientCategoryRepository ingredientCategoryRepository;
    private final AisleRepository aisleRepository;
    private final CuisineRepository cuisineRepository;
    private final MealTypeRepository mealTypeRepository;
    private final AllergyRestrictionRepository allergyRestrictionRepository;
    private final DietRestrictionRepository dietRestrictionRepository;

    @PostConstruct
    public void loadUnits() {
        Map<String, String> units = Map.of(
        "Gram", "g",
        "Kilogram", "kg",
        "Liter ", "L",
        "Milliliter", "mL",
        "Cup", "c",
        "Tablespoon", "tbsp",
        "Teaspoon", "tsp",
        "Piece", "pcs",
        "Ounce", "oz",
        "Pound", "lbs"
        );
        units.forEach((name, display) -> {
            if (unitRepository.findByName(name) == null) {
                unitRepository.save(new Unit(null, name, display));
            }
        });
    }

    @PostConstruct
    public void loadIngredientCategories() {
        List<String> aisleNames = List.of(
        "Baking and Dry Goods",
        "Dairy and Eggs",
        "Meat and Seafood",
        "Snacks and Sweets",
        "Oils, Sauces and Condiments",
        "Beverages",
        "Produce and Frozen",
        "Ethnic and Specialty Foods",
        "Health and Gluten-Free",
        "Other"
        );

        Map<String, Aisle> aisleMap = new HashMap<>();
        for (String aisleName : aisleNames) {
            Aisle aisle = aisleRepository.findByName(aisleName).orElseGet(() -> aisleRepository.save(new Aisle(null, aisleName, new ArrayList<>())));
            aisleMap.put(aisleName, aisle);
        }

        Map<String, String> ingredientCategories = Map.ofEntries(
            Map.entry("Baking", "Baking and Dry Goods"),
            Map.entry("Condiments", "Oils, Sauces and Condiments"),
            Map.entry("Nuts", "Snacks and Sweets"),
            Map.entry("Health Foods", "Health and Gluten-Free"),
            Map.entry("Savory Snacks", "Snacks and Sweets"),
            Map.entry("Beverages", "Beverages"),
            Map.entry("Spices and Seasonings", "Oils, Sauces and Condiments"),
            Map.entry("Milk, Eggs, Other Dairy", "Dairy and Eggs"),
            Map.entry("Produce", "Produce and Frozen"),
            Map.entry("Pasta and Rice", "Baking and Dry Goods"),
            Map.entry("Ethnic Foods", "Ethnic and Specialty Foods"),
            Map.entry("Not in Grocery Store/Homemade", "Other"),
            Map.entry("Bakery/Bread", "Baking and Dry Goods"),
            Map.entry("Tea and Coffee", "Beverages"),
            Map.entry("Refrigerated", "Dairy and Eggs"),
            Map.entry("Meat", "Meat and Seafood"),
            Map.entry("Seafood", "Meat and Seafood"),
            Map.entry("Canned and Jarred", "Oils, Sauces and Condiments"),
            Map.entry("Gourmet", "Ethnic and Specialty Foods"),
            Map.entry("Cheese", "Dairy and Eggs"),
            Map.entry("Frozen", "Produce and Frozen"),
            Map.entry("Sweet Snacks", "Snacks and Sweets"),
            Map.entry("Dried Fruits", "Snacks and Sweets"),
            Map.entry("Nut butters, Jams, and Honey", "Oils, Sauces and Condiments"),
            Map.entry("Gluten Free", "Health and Gluten-Free"),
            Map.entry("Online", "Other"),
            Map.entry("Alcoholic Beverages", "Beverages"),
            Map.entry("Grilling Supplies", "Other"),
            Map.entry("Oil, Vinegar, Salad Dressing", "Oils, Sauces and Condiments"),
            Map.entry("Cereal", "Baking and Dry Goods"),
            Map.entry("Bread", "Baking and Dry Goods")
        );
        
        for (Map.Entry<String, String> entry : ingredientCategories.entrySet()) {
            String categoryName = entry.getKey();
            String aisleName = entry.getValue();
            if (ingredientCategoryRepository.findByName(categoryName).isEmpty()) {
                IngredientCategory category = new IngredientCategory();
                category.setName(categoryName);
                category.setAisle(aisleMap.get(aisleName));
                ingredientCategoryRepository.save(category);
            }
        }
    }

    @PostConstruct
    public void loadCuisines() {
        List<String> cuisines = List.of(
            "African","Asian","American",
            "British", "Cajun", "Caribbean",
            "Chinese", "Eastern European", "European",
            "French", "German", "Greek",
            "Indian", "Irish", "Italian",
            "Japanese", "Jewish", "Korean",
            "Latin American", "Mediterranean", "Mexican",
            "Middle Eastern", "Nordic", "Southern",
            "Spanish", "Thai", "Vietnamese"
        );

        cuisines.forEach((name) -> {
            if (cuisineRepository.findByName(name) == null) {
                cuisineRepository.save(new Cuisine(null, name));
            }
        });
    }

    @PostConstruct
    public void loadMealTypes() {
        List<String> mealTypes = List.of(
            "main course", "bread", "marinade",
            "side dish", "breakfast", "fingerfood",
            "dessert", "soup", "snack",
            "appetizer", "beverage", "drink",
            "salad", "sauce"
        );

        mealTypes.forEach((name) -> {
            if(mealTypeRepository.findByName(name) == null) {
                mealTypeRepository.save(new MealType(null, name));
            }
        });
    }

    @PostConstruct
    public void loadAllergies() {
        List<String> allergies = List.of(
            "Dairy", "Peanut", "Soy",
            "Egg", "Seafood", "Sulfite",
            "Gluten", "Sesame", "Tree Nut",
            "Grain", "Shellfish", "Wheat" 
        );

        allergies.forEach((name) -> {
            if(allergyRestrictionRepository.findByName(name) == null) {
                allergyRestrictionRepository.save(new AllergyRestriction(null, name));
            }
        });
    }

    @PostConstruct
    public void loadDiets() {
        List<String> diets = List.of(
            "Gluten Free", "Ketogenic", "Vegetarian",
            "Lacto-Vegetarian", "Ovo-Vegetarian", "Vegan",
            "Pescetarian", "Paleo", "Primal", 
            "Low FODMAP", "Whole30"
        );

        diets.forEach((name) -> {
           if(dietRestrictionRepository.findByName(name) == null) {
            dietRestrictionRepository.save(new DietRestriction(null, name));
           } 
        });
    }
}
