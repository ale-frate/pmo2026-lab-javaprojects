package appello.sol;

public enum Food {

    PASTA("Pasta", 350.0),
    CHICKEN("Chicken", 165.0),
    AVOCADO("Avocado", 160.0);

    private final String name;
    private final double caloriesPer100Grams;

    Food(String name, double caloriesPer100Grams) {
        this.name = name;
        this.caloriesPer100Grams = caloriesPer100Grams;
    }

    public String getName() {
        return name;
    }

    public double getCaloriesPer100Grams() {
        return caloriesPer100Grams;
    }
}
