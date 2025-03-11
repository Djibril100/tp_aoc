package fr.istic.aoc.proxy;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import fr.istic.aoc.capteur.Capteur;
import fr.istic.aoc.capteur.CapteurAsync;
import fr.istic.aoc.capteur.ObserveurDeCapteur;
import fr.istic.aoc.capteur.ObserveurDeCapteurAsync;
import fr.istic.aoc.MI.*;

public class Canal implements CapteurAsync, ObserveurDeCapteurAsync {
	

	
	private ScheduledExecutorService scheduler;
	private ObserveurDeCapteur afficheur;
	private Capteur capteur;
	private int compteurCopy;
	
	private Random random;
	
	public Canal(ScheduledExecutorService scheduler, ObserveurDeCapteur afficheur) {
		this.scheduler = scheduler;
		this.afficheur = afficheur;
		this.afficheur.setCapteur(this);
		
		try {
			this.random = SecureRandom.getInstanceStrong();
		} catch(NoSuchAlgorithmException e) {
			//logger.log(Level.SEVERE, e.getMessage());
			System.out.println(e.getMessage());
		}
	}
	
	@Override
	public Future<Integer> update(Capteur capteur){
		// on effectue la copie de la valeur du capteur
		this.compteurCopy = capteur.getValue();
		// on associe l'update du canal du scheduler afin d'assurer son execution
		scheduler.schedule(new Update(afficheur), random.nextInt(250), TimeUnit.MILLISECONDS);
		return null;
	}
	
	@Override
	public Future<Integer> getValue(){
		return scheduler.schedule(new GetValue(this), random.nextInt(1), TimeUnit.MILLISECONDS);
	}
	
	@Override
	public Capteur getCapteur() {
		return capteur;
	}
	
	@Override
	public int getCurrentValue() {
		return compteurCopy;
	}
	
	@Override
	public void setCapteur(Capteur capteur) {
		this.capteur = capteur;
	}
	
	@Override
	public ObserveurDeCapteur getAfficheur() {
		return this.afficheur;
	}

}
