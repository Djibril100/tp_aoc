package fr.istic.aoc.MI;

import java.util.concurrent.Callable;
import fr.istic.aoc.capteur.CapteurAsync;

/**
 * Classe permettant de récupérer la valeur courante d'un capteur de manière asynchrone.
 * Implémente l'interface {@link Callable} pour permettre une exécution différée.
 */
public class GetValue implements Callable<Integer> {

    /** Référence au capteur asynchrone. */
    private CapteurAsync canal;

    /**
     * Constructeur initialisant le capteur asynchrone.
     *
     * @param canal Le capteur asynchrone associé.
     */
    public GetValue(CapteurAsync canal) {
        this.canal = canal;
    }

    /**
     * Récupère la valeur actuelle du capteur.
     *
     * @return La valeur actuelle du capteur.
     * @throws Exception En cas d'erreur lors de la récupération.
     */
    @Override
    public Integer call() throws Exception {
        return canal.getCurrentValue();
    }
}
