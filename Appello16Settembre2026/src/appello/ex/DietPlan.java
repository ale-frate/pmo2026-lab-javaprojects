package appello.ex;

import java.util.Set;

/**
 * Rappresenta un piano alimentare organizzato in pasti. A ogni alimento di un
 * pasto e associato l'apporto calorico calcolato per uno specifico paziente.
 */
public interface DietPlan {

    /**
     * Aggiunge un alimento a uno specifico pasto del piano del paziente per cui quel piano è stato creato
     *
     * L'apporto calorico associato all'alimento viene calcolato come:
     *
     * caloriePer100Grammi * porzioneStandardInGrammi (dello specifico paziente) / 100
     *
     * @param food l'alimento da aggiungere
     * @param meal il pasto in cui inserire l'alimento
     *
     * @throws IllegalArgumentException se l'alimento e già presente nel pasto
     * 
     * @throws IllegalStateException se il limite calorico dello specifico
     *         pasto verrebbe superato
     */
	 //public void addFood(Food food, Meal meal);

    /**
     * Rimuove da tutti i pasti del piano l'alimento avente il nome indicato.
     *
     * Se l'alimento non è presente, l'operazione non produce effetti.
     *
     * @param foodName il nome dell'alimento da rimuovere
     */
    void removeFood(String foodName);

    /**
     * Restituisce l'insieme degli alimenti presenti nello specifico pasto del piano
     *
     * @param meal il pasto da considerare
     * @return gli alimenti del pasto
     */
    //Set<Food> getFoodsForMeal(Meal meal);

    /**
     * Restituisce l'apporto calorico complessivo dello specifico pasto.
     *
     * NON è CONSENTITO ricalcolare le calorie dei singoli alimenti in questo
     * metodo: devono essere utilizzati i valori memorizzati all'inserimento.
     *
     * @param meal il pasto da considerare
     * @return l'apporto calorico del pasto; 0.0 se il pasto e vuoto
     */
    //double getCaloriesForMeal(Meal meal);

    /**
     * Restituisce l'apporto calorico dell'intera giornata, ottenuto sommando
     * i valori gia memorizzati per tutti i pasti.
     *
     * @return l'apporto calorico complessivo del piano
     */
    double getTotalCalories();
}
