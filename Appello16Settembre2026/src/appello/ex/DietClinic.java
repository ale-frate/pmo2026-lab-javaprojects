package appello.ex;

import java.util.Optional;
import java.util.Set;

/**
 * Rappresenta un centro nutrizionale che gestisce un insieme di pazienti
 * e i relativi piani alimentari.
 */
public interface DietClinic {

    /**
     * Registra un paziente nel centro, verificando che i suoi dati siano corretti.
     * 
     * Lancia eccezione se i parametri del pazienti non sono validi 
     * (si legga nella consegna della classe di test i valori ammessi)
     *
     * @param patient il paziente da registrare
     */
    //void registerPatient(Patient patient);
    
    /**
     * Associa un piano alimentare a un paziente.
     *
     * Se il paziente aveva già un piano associato, il piano precedente viene sostituito.
     *
     * @param patient il paziente a cui associare il piano
     * @param plan, il piano da associare
     * 
     */
    //void addPlanToPatient(Patient patient, DietPlan plan);
	
	/**
     * Restituisce il piano alimentare associato al paziente.
     *
     * Se il paziente non ha già piano associato, restituisce un optional vuoto.
     *
     * @param patient il paziente di cui cercare il piano
     * @return un optional contenente il piano associato se presente, oppure un optional vuoto in caso contrario
     * 
     */
    //Optional<DietPlan> getPlanOfPatient(Patient patient);

    /**
     * Restituisce l'insieme dei nomi degli alimenti previsti per uno specifico
     * pasto di uno specifico paziente.
     *
     * Ogni alimento compare una sola volta nel risultato.
     *
     * @param meal il pasto da considerare
     * @param patient il paziente di cui vogliamo conoscere il piano alimentare
     * @return l'insieme dei nomi degli alimenti presenti nel pasto indicato
     *         di almeno un piano
     */
    //Set<String> getFoodsForMeal(Patient patient, Meal meal);
}
