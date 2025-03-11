package fr.istic.aoc.capteur;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

import fr.istic.aoc.afficheur.Afficheur;
import fr.istic.aoc.proxy.Canal;
import fr.istic.aoc.strategy.AlgoDiffusion;
import fr.istic.aoc.strategy.DiffusionAtomique;

public class CapteurImpl implements Capteur {

	private List<AlgoDiffusion> diffusions;
	private Set<ObserveurDeCapteurAsync> canaux;
	private int compteur;
	private boolean lock;
	private int pendingReading;
	private List<String> subSuit;

	public static AlgoDiffusion algo = new DiffusionAtomique();

	public CapteurImpl(List<AlgoDiffusion> algorithmes, List<String> suit) {
		this.compteur = 0;
		this.diffusions = algorithmes;
		this.canaux = new HashSet<>();
		algorithmes.forEach(a -> a.configure(this));
		this.subSuit = suit;
	}

	@Override
	public void attach(ObserveurDeCapteurAsync canal) throws NullPointerException {
		if (canal == null) {
			throw new NullPointerException("Le canal ne doit pas être null");
		}
		this.canaux.add(canal);
		canal.setCapteur(this); // Correction : Associer le capteur à l'observateur
	}

	@Override
	public void dettach(ObserveurDeCapteurAsync canal) {
		if (canal == null) {
			throw new NullPointerException("Le canal ne doit pas être null");
		}
		this.canaux.remove(canal);
		canal.setCapteur(null);
	}

	@Override
	public Integer getValue() {
		return this.compteur;
	}

	@Override
	public void tick() {
		this.compteur++; // Correction : Mise à jour du compteur avant diffusion
		algo.execute(); // Exécuter la stratégie de diffusion
	}

	@Override
	public void lock() {
		this.lock = true;
	}

	@Override
	public void unlock() {
		this.lock = false;
	}

	@Override
	public boolean isLock() {
		return lock;
	}

	@Override
	public Iterator<ObserveurDeCapteurAsync> iterator() {
		return this.canaux.iterator();
	}
	
	@Override
	public List<ObserveurDeCapteurAsync> getCanaux() {
	    return new ArrayList<>(canaux);
	}

	@Override
	public synchronized void pushNotification() {
		this.pendingReading++;
		System.out.println("Notification envoyée. En attente : " + this.pendingReading);
	}

	@Override
	public void readValue(ObserveurDeCapteur afficheur) {
		if (this.pendingReading > 0) {
			this.pendingReading--;
		}
		int lastValue = afficheur.lastValue();
		if (!subSuit.contains(String.valueOf(lastValue))) {
			subSuit.add(String.valueOf(lastValue));
		}
	}

	@Override
	public int getPendingNotifications() {
		return this.pendingReading;
	}

	@Override
	public void createDiffusionService(ScheduledExecutorService executor, int nbCanaux) {
		if (nbCanaux < 1) {
			throw new IllegalArgumentException("Il doit avoir au moins un canal.");
		}
		for (int i = 1; i <= nbCanaux; i++) {
			Afficheur afficheur = new Afficheur("afficheur"+i);
			Canal canal = new Canal(executor, afficheur);
			this.attach(canal);
		}
	}
}
