package fr.istic.aoc.strategy;

import java.util.Iterator;

import fr.istic.aoc.capteur.Capteur;
import fr.istic.aoc.capteur.ObserveurDeCapteurAsync;

public class DiffusionSequentielle implements AlgoDiffusion {
	
	private Capteur capteur;

	@Override
	public void configure(Capteur capteur) {
		this.capteur = capteur;
		
	}

	@Override
	public void execute() {
		
		/**
		 * S'il n'y pas de lecture en cours alors les canaux pourront transmettre
		 * la valeur produite. Sinon, on passe la prochaine valeur, ainsi de suite.
		 * */
		if (capteur.getPendingNotifications() < 1) {
			
			Iterator<ObserveurDeCapteurAsync> iteratorCanaux = this.capteur.iterator();
			
			while(iteratorCanaux.hasNext()) {
				iteratorCanaux.next().update(capteur);
				capteur.pushNotification();
			}
		}
		
	}

}
