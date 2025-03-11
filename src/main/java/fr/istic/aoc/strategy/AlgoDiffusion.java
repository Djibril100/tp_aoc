package fr.istic.aoc.strategy;

import fr.istic.aoc.capteur.Capteur;

/**
 * Interface représentant un algorithme de diffusion.
 * Définit les méthodes nécessaires pour configurer et exécuter une stratégie de diffusion.
 */
public interface AlgoDiffusion {
    
    /**
     * Configure l'algorithme pour un capteur donné.
     * 
     * @param capteur Le capteur associé à l'algorithme de diffusion
     */
    void configure(Capteur capteur);
    
    /**
     * Exécute l'algorithme de diffusion.
     * 
     * @pre La méthode {@code configure(Capteur capteur)} doit avoir été appelée auparavant.
     */
    void execute();
}