package appello.sol;

public enum Meal {

    BREAKFAST("Breakfast", 600.0),
    LUNCH("Lunch", 1000.0),
    DINNER("Dinner", 800.0);

    private final String name;
    private final double maximumCalories;

    Meal(String name, double maximumCalories) {
        this.name = name;
        this.maximumCalories = maximumCalories;
    }

    public String getName() {
        return name;
    }

    public double getMaximumCalories() {
        return maximumCalories;
    }
}
