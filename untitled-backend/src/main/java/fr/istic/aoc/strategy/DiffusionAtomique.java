package fr.istic.aoc.strategy;

import java.util.Iterator;

import fr.istic.aoc.capteur.Capteur;
import fr.istic.aoc.capteur.ObserveurDeCapteurAsync;

public class DiffusionAtomique implements AlgoDiffusion {
	
	private Capteur capteur;

	@Override
	public void configure(Capteur capteur) {
		this.capteur = capteur;
		
	}

	@Override
	public void execute() {
		
		/**
		 * si un observer est bloqué, tout le système attendra
		 * **/
		while(!this.capteur.isLock()) {
			this.capteur.lock();
			Iterator<ObserveurDeCapteurAsync> iteratorCanaux = this.capteur.iterator();
			
			while(iteratorCanaux.hasNext()) {
				iteratorCanaux.next().update(capteur);
				capteur.pushNotification();
			}
		}
		
		/**
		 * On reste en attente du dernier afficheur afin de passer la valeur suivante:
		 * attente active
		 */
		String tries = "";
		while(capteur.getPendingNotifications() > 0) {
			tries = tries = "*";
		}
		
		capteur.unlock();
		
	}

}
