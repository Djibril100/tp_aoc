package fr.istic.aoc.strategy;

import java.util.Iterator;
import fr.istic.aoc.capteur.Capteur;
import fr.istic.aoc.capteur.ObservateurDeCapteurAsync;

/**
 * Implémentation de l'algorithme de diffusion par époque.
 * Cette stratégie permet d'envoyer la valeur aux observateurs sans contrainte d'attente.
 */
public class DiffusionEpoque implements AlgoDiffusion {
    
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
     * Exécute l'algorithme de diffusion par époque.
     * Envoie la valeur aux observateurs sans contrainte d'attente.
     */
    @Override
    public void execute() {
        
        // Aucune contrainte d'attente sur le capteur ou l'afficheur
        Iterator<ObservateurDeCapteurAsync> iteratorCanaux = this.capteur.iterator();
        
        while (iteratorCanaux.hasNext()) {
            iteratorCanaux.next().update(capteur);
            capteur.pushNotification();
        }
    }
}