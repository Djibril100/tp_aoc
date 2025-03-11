package fr.istic.aoc.mi;

import java.util.concurrent.Callable;

import fr.istic.aoc.afficheur.Afficheur;
import fr.istic.aoc.capteur.ObservateurDeCapteur;

/**
 * Classe représentant une tâche asynchrone permettant de mettre à jour un afficheur
 * en récupérant la valeur de son capteur associé.
 */
public class Update implements Callable<Void> {

    /** L'afficheur observateur qui sera mis à jour. */
    private ObservateurDeCapteur afficheur;

    /**
     * Constructeur de la classe Update.
     *
     * @param afficheCapteur L'afficheur qui doit être mis à jour.
     */
    public Update(ObservateurDeCapteur afficheCapteur) {
        this.afficheur = afficheCapteur;
    }

    /**
     * Exécute la mise à jour de l'afficheur en récupérant la valeur actuelle du capteur.
     *
     * @return Toujours null, car cette tâche n'a pas de valeur de retour.
     * @throws Exception En cas d'erreur lors de l'exécution.
     */
    @Override
    public Void call() throws Exception {
        afficheur.update(((Afficheur) afficheur).getCanal());
        return null;
    }
}
