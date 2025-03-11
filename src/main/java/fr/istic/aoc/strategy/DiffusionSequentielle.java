package fr.istic.aoc.strategy;

import java.util.Iterator;
import fr.istic.aoc.capteur.Capteur;
import fr.istic.aoc.capteur.ObservateurDeCapteurAsync;

/**
 * Implémentation de l'algorithme de diffusion séquentielle.
 * Cette stratégie permet de transmettre la valeur uniquement si aucune lecture n'est en cours.
 */
public class DiffusionSequentielle implements AlgoDiffusion {
    
    /**
     * Capteur associé à l'algorithme de diffusion.
     */
    private Capteur capteur;

    /**
     * Configure l'algorithme en associant un capteur.
     * 
     * @param capteur Le capteur à associer
     */
    @Override
    public void configure(Capteur capteur) {
        this.capteur = capteur;
    }

    /**
     * Exécute l'algorithme de diffusion séquentielle.
     * Ne transmet la valeur que si aucune lecture n'est en cours.
     */
    @Override
    public void execute() {
        
        // S'il n'y a pas de lecture en cours, alors on transmet la valeur
        if (capteur.getPendingNotifications() < 1) {
            Iterator<ObservateurDeCapteurAsync> iteratorCanaux = this.capteur.iterator();
            
            while (iteratorCanaux.hasNext()) {
                iteratorCanaux.next().update(capteur);
                capteur.pushNotification();
            }
        }
    }
}