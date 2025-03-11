package fr.istic.aoc.strategy;

import fr.istic.aoc.capteur.Capteur;

public interface AlgoDiffusion {
	
	/**
	 * Etape de configuration de l'algorithme: permet de dire pour quel capteur l'algo
	 * @param capteur description blabla
	 * */
	void configure(Capteur capteur);
	
	/**
	 * permet d'éxecuter l'algorithme
	 * @pre: configure(Capteur capteur) est exécutée.
	 * */
	void execute();
	
	

}
