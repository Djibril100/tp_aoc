package fr.istic.aoc.MI;

import java.util.concurrent.Callable;

import fr.istic.aoc.afficheur.Afficheur;
import fr.istic.aoc.capteur.ObserveurDeCapteur;

public class Update implements Callable<Void> {

	private ObserveurDeCapteur afficheur;
	
	public Update(ObserveurDeCapteur afficheCapteur) {
		this.afficheur = afficheCapteur;
	}
	
	@Override
	public Void call() throws Exception {
		afficheur.update(((Afficheur) afficheur).getCanal());
		return null;
	}
}
