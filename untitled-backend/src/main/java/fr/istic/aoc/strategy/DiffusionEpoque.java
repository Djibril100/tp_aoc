package fr.istic.aoc.strategy;

import java.util.Iterator;

import fr.istic.aoc.capteur.Capteur;
import fr.istic.aoc.capteur.ObserveurDeCapteurAsync;

public class DiffusionEpoque implements AlgoDiffusion {
	
	private Capteur capteur;

	@Override
	public void configure(Capteur capteur) {
		this.capteur = capteur;
		
	}

	@Override
	public void execute() {
		
		/**
		 * Aucune contrainte d'attente sur le capteur ou l'afficheur
		 * */
		Iterator<ObserveurDeCapteurAsync> iteratorCanaux = this.capteur.iterator();
		
		while(iteratorCanaux.hasNext()) {
			iteratorCanaux.next().update(capteur);
			capteur.pushNotification();
		}
		
	}

}
