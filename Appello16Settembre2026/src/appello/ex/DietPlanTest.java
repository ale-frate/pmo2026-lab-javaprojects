package appello.ex;

import static org.junit.Assert.*;

import java.util.Set;
import org.junit.Before;
import org.junit.Test;


/*
 * Implementare l'interfaccia DietClinic che realizza il concetto di un centro
 * nutrizionale che deve gestire un insieme di piani alimentari per un insieme
 * di pazienti.
 *
 * Un piano alimentare giornaliero è organizzato in tre pasti (Meal):
 * BREAKFAST, che non puo superare 600.0 calorie;
 * LUNCH, che non puo superare 1000.0 calorie;
 * DINNER, che non puo superare 800.0 calorie.
 *
 * Ogni pasto contiene un insieme di alimenti (Food). A ciascun alimento è
 * associato l'apporto calorico previsto. In particolare sono definiti:
 * PASTA, a cui sono associate 350.0 calorie ogni 100 grammi;
 * CHICKEN, a cui sono associate 165.0 calorie ogni 100 grammi;
 * AVOCADO, a cui sono associate 160.0 calorie ogni 100 grammi.
 *
 * Un paziente è caratterizzato, in quest'ordine, da un nome, un'età, un peso e dalla dimensione
 * in grammi della porzione standard prevista per ogni alimento del piano per quello specifico paziente.
 * Di conseguenza, per ogni paziente, l'apporto calorico associato a un alimento è pari a:
 *   "calorie ogni 100 grammi definite per lo specifico alimento"
 *   * "dimensione in grammi della porzione standard del paziente" / 100
 *   
 *   
 * Il DietPlan viene creato per ogni specifico paziente, e personalizzato in base alle sue caratteristiche.
 *   
 * Diversi metodi sono documentati nell'interfaccia DietPlan, con i quali è
 * possibile aggiungere un alimento a un pasto, rimuovere un alimento
 * dall'intera giornata e ottenere alimenti e calorie dei singoli pasti, 
 * tenendo conto delle seguenti regole:
 *
 * - lo stesso alimento può comparire in pasti diversi, ma non può essere
 *   inserito due volte nello stesso pasto;
 *
 * - quando si aggiunge un alimento, 
 * 	 va verificato che non venga superato il limite calorico dello
 *   specifico pasto considerata la porzione standard del paziente;
 *   
 * Il centro nutrizionale deve poter registrare nuovi pazienti con il loro
 * piano alimentare. Se un paziente e già registrato, il piano precedente deve
 * essere sostituito.
 * 
 * - si stabilisce che i pazienti con età inferiore a 12 anni o superiore a 90
 *   anni, con peso inferiore a 30 kg o superiore a 250 kg, oppure con una
 *   porzione standard inferiore a 50 grammi o superiore a 500 grammi, abbiano
 *   dati non validi. Pertanto, quando inseriti nell'anagrafe della clinica, 
 *   viene lanciata un'eccezione
 *
 * Il centro deve inoltre restituire l'insieme dei nomi degli alimenti previsti
 * per uno specifico pasto di uno specifico paziente e ha altre funzionalità ausiliarie 
 * documentate nell'interfaccia DietClinic.
 *
 * La buona progettazione della soluzione, utilizzando pattern che portino a
 * codice succinto e che evitino ripetizioni, concorre al raggiungimento del
 * punteggio pieno, cosi come l'utilizzo di meccanismi avanzati quali lambda
 * expression e stream.
 */

public class DietPlanTest {

    /*private DietClinic clinic;

    private Patient mario;
    private Patient anna;
    private Patient luca;

    @Before
    public void setUp() {
        clinic = new DietClinicImpl();

        mario = new Patient("Mario", 30, 75, 100);
        anna = new Patient("Anna", 110, 60, 100); // non valida
        luca = new Patient("Luca", 40, 85, 150);
    }
    
    @Test
    public void testInvalidPatientData() {
    
    	IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> clinic.registerPatient(
                                anna
                        ));

        assertEquals(
                "Invalid patient data",
                ex.getMessage()
        );
    }

   @Test
    public void testAddFoodToMeal() {
	   
       DietPlan plan = new DietPlanImpl(mario);
       
       plan.addFood(Food.PASTA, Meal.LUNCH);

       assertEquals(1, plan.getFoodsForMeal(Meal.LUNCH).size());
       assertTrue(plan.getFoodsForMeal(Meal.BREAKFAST).isEmpty());
    }

    @Test
    public void testDuplicateFoodInSameMeal() {
    	
        DietPlan plan = new DietPlanImpl(mario);
        
        plan.addFood(Food.PASTA, Meal.LUNCH);
        // Lo stesso alimento è invece ammesso in un pasto differente.
        plan.addFood(Food.PASTA, Meal.DINNER);

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> plan.addFood(
                                Food.PASTA,
                                Meal.LUNCH
                        ));

        assertEquals(
                "Duplicate food",
                ex.getMessage()
        );
    }

    

    @Test
    public void testRemoveFoodFromAllMeals() {
    	
        DietPlan plan = new DietPlanImpl(mario);
        
        plan.addFood(Food.PASTA, Meal.BREAKFAST);
        assertFalse(plan.getFoodsForMeal(Meal.BREAKFAST).isEmpty());
        
        plan.addFood(Food.PASTA, Meal.LUNCH);
        assertFalse(plan.getFoodsForMeal(Meal.LUNCH).isEmpty());
        
        plan.addFood(Food.CHICKEN, Meal.LUNCH);
        assertEquals(2, plan.getFoodsForMeal(Meal.LUNCH).size());

        plan.removeFood("Pasta");

        assertTrue(plan.getFoodsForMeal(Meal.BREAKFAST).isEmpty());
        assertEquals(1, plan.getFoodsForMeal(Meal.LUNCH).size());
        
        assertTrue(
                plan.getFoodsForMeal(Meal.LUNCH).contains(Food.CHICKEN)
        );
        assertEquals(165.0, plan.getTotalCalories(), 0.001);
    }

    @Test
    public void testCaloriesForMeal() {
        DietPlan plan = new DietPlanImpl(mario);
        plan.addFood(Food.PASTA, Meal.LUNCH);
        plan.addFood(Food.CHICKEN, Meal.LUNCH);
        plan.addFood(Food.AVOCADO, Meal.DINNER);

        double lunchCalories = plan.getCaloriesForMeal(Meal.LUNCH);

        assertEquals(515.0, lunchCalories, 0.001);
        assertEquals(675.0, plan.getTotalCalories(), 0.001);
    }

    @Test
    public void testRegisterPatientsAndFoodsForMeal() {
        DietPlan marioPlan = new DietPlanImpl(mario);
        marioPlan.addFood(Food.PASTA, Meal.LUNCH);
        marioPlan.addFood(Food.CHICKEN, Meal.BREAKFAST);

        DietPlan lucaPlan = new DietPlanImpl(luca);
        lucaPlan.addFood(Food.PASTA, Meal.LUNCH);
        lucaPlan.addFood(Food.AVOCADO, Meal.LUNCH);

        clinic.registerPatient(mario);
        clinic.registerPatient(luca);
        
        assertTrue(clinic.getPlanOfPatient(mario).isEmpty());
        
        clinic.addPlanToPatient(mario, marioPlan);
        assertFalse(clinic.getPlanOfPatient(mario).isEmpty());
        
        clinic.addPlanToPatient(luca, lucaPlan);

        Set<String> foods = clinic.getFoodsForMeal(luca, Meal.LUNCH);

        assertTrue(foods.contains("Pasta"));
        assertTrue(foods.contains("Avocado"));
        assertFalse(foods.contains("Chicken"));
        assertEquals(2, foods.size());
    }

    @Test
    public void testMaximumCaloriesForMeal() {
    	Patient paolo = new Patient("Paolo", 35, 90, 400);
        DietPlan plan = new DietPlanImpl(paolo);
        

        // 660 calorie: il primo alimento rientra nel limite del pranzo.
        plan.addFood(Food.CHICKEN, Meal.LUNCH);

        // Altre 640 calorie porterebbero il pranzo a 1300 calorie.
        IllegalStateException ex =
                assertThrows(IllegalStateException.class,
                        () -> plan.addFood(
                                Food.AVOCADO,
                                Meal.LUNCH
                        ));

        assertEquals(
                "Maximum calories for meal exceeded",
                ex.getMessage()
        );
    }*/
}
