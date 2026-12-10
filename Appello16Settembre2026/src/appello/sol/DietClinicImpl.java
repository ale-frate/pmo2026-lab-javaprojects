package appello.sol;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class DietClinicImpl implements DietClinic {

    private final Map<Patient, Optional<DietPlan>> patients = new HashMap<>();
    private static final String ERROR_ARG = "Invalid patient data";

    public void registerPatient(Patient patient) {
    	if(!patient.isValid()) {
    		throw new IllegalArgumentException(ERROR_ARG);
    	}
        patients.put(patient, Optional.empty());
    }

    
    public Set<String> getFoodsForMeal(Patient patient, Meal meal) {
    	
    	return patients.get(patient).get().getFoodsForMeal(meal).stream()
    		.map(f -> f.getName())
    		.collect(Collectors.toSet());
    	
    }

	public void addPlanToPatient(Patient patient, DietPlan plan) {
		patients.put(patient, Optional.ofNullable(plan));
	}


	public Optional<DietPlan> getPlanOfPatient(Patient patient) {
		return patients.get(patient);
	}
}
