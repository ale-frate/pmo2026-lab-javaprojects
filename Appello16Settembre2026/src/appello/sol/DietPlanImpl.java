package appello.sol;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class DietPlanImpl implements DietPlan {

    private static final String ERROR_ARG = "Duplicate food";
    private static final String ERROR_STATE = "Maximum calories for meal exceeded";
    private final Patient p;

    private final Map<Meal, Map<Food, Double>> foodsByMeal;
    
    public DietPlanImpl(Patient patient) {
    	this.p = patient;
    	this.foodsByMeal = new HashMap<>();
    }

  
    public void addFood(Food food, Meal meal) {

        Map<Food, Double> foods = foodsByMeal.computeIfAbsent(meal, m -> new HashMap<Food, Double>());

        if (foods.containsKey(food)) {
            throw new IllegalArgumentException(ERROR_ARG);
        }

        double calories = food.getCaloriesPer100Grams() * p.getStandardPortionGrams() / 100.0;

        if (getCaloriesForMeal(meal) + calories > meal.getMaximumCalories()) {
            throw new IllegalStateException(ERROR_STATE);
        }

        foods.put(food, calories);
    }

    public void removeFood(String foodName) {
        foodsByMeal.values().forEach(foods ->
                foods.entrySet().removeIf(entry ->
                        entry.getKey().getName().equals(foodName)
                )
        );

        foodsByMeal.entrySet().removeIf(entry -> entry.getValue().isEmpty());
    }

    
    public Set<Food> getFoodsForMeal(Meal meal) {
    	// copia difensiva
        return Set.copyOf(
                foodsByMeal.getOrDefault(meal, Map.of()).keySet()
        );
    }

    
    public double getCaloriesForMeal(Meal meal) {
        return foodsByMeal.getOrDefault(meal, Map.of())
                .values()
                .stream()
                .mapToDouble(Double::doubleValue)
                .sum();
    }


    public double getTotalCalories() {
        return foodsByMeal.keySet()
                .stream()
                .mapToDouble(this::getCaloriesForMeal)
                .sum();
    }
}
