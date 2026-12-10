package appello.sol;

public class Patient {

	private static final int MIN_AGE = 12;
	private static final int MAX_AGE = 90;

	private static final double MIN_WEIGHT = 30.0;
	private static final double MAX_WEIGHT = 250.0;

	private static final int MIN_STANDARD_PORTION_GRAMS = 50;
	private static final int MAX_STANDARD_PORTION_GRAMS = 500;

	private final String name;
	private int age;
	private double weight;
	private final int standardPortionGrams;

	public Patient(String name, int age, double weight, int standardPortionGrams) {
	    this.name = name;
	    this.age = age;
	    this.weight = weight;
	    this.standardPortionGrams = standardPortionGrams;
	}

	public boolean isValid() {
	    return age >= MIN_AGE &&
	           age <= MAX_AGE &&
	           weight >= MIN_WEIGHT &&
	           weight <= MAX_WEIGHT &&
	           standardPortionGrams >= MIN_STANDARD_PORTION_GRAMS &&
	           standardPortionGrams <= MAX_STANDARD_PORTION_GRAMS;
	}

    public int getStandardPortionGrams() {
        return standardPortionGrams;
    }

    public String getName() {
        return name;
    }
}
