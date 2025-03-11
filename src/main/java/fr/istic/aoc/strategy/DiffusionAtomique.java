package fr.istic.aoc.strategy;

import java.util.Iterator;
import fr.istic.aoc.capteur.Capteur;
import fr.istic.aoc.capteur.ObservateurDeCapteurAsync;

/**
 * Implémentation de l'algorithme de diffusion atomique.
 * Cette stratégie garantit que tous les observateurs reçoivent la même valeur
 * avant que la prochaine valeur ne soit diffusée.
 */
public class DiffusionAtomique implements AlgoDiffusion {
    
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
     * Exécute l'algorithme de diffusion atomique.
     * Assure que tous les observateurs reçoivent la valeur avant de continuer.
     */
    @Override
    public void execute() {
        
        // Si un observer est bloqué, tout le système attendra
        while (!this.capteur.isLock()) {
            this.capteur.lock();
            Iterator<ObservateurDeCapteurAsync> iteratorCanaux = this.capteur.iterator();
            
            while (iteratorCanaux.hasNext()) {
                iteratorCanaux.next().update(capteur);
                capteur.pushNotification();
            }
        }
        
        // Attente active du dernier afficheur avant de passer à la valeur suivante
        while (capteur.getPendingNotifications() > 0) {
            // Boucle d'attente active
        }
        
        capteur.unlock();
    }
}