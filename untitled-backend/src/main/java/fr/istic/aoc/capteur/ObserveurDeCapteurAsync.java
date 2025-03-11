package fr.istic.aoc.capteur;

import java.util.concurrent.Future;

public interface ObserveurDeCapteurAsync {
	
	/**
	 * utiliser par le sujet pour notifier le this
	 * @param capteur: sujet qui est à l'origine de la notification
	 * */
	Future<Integer> update(Capteur capteur);
	
	/**
	 * associe l'observateur à son sujet
	 * @param capteur: sujet auquel this est rattaché
	 * */
	void setCapteur(Capteur capteur);
	
	ObserveurDeCapteur getAfficheur();

}
