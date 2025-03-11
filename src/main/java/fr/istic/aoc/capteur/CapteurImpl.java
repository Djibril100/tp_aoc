package fr.istic.aoc.capteur;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

import fr.istic.aoc.afficheur.Afficheur;
import fr.istic.aoc.proxy.Canal;
import fr.istic.aoc.strategy.AlgoDiffusion;
import fr.istic.aoc.strategy.DiffusionAtomique;

/**
 * Implémentation d'un capteur qui suit un algorithme de diffusion.
 * Il notifie ses observateurs (canaux) et gère un mécanisme de verrouillage pour la synchronisation.
 */
public class CapteurImpl implements Capteur {

    private List<AlgoDiffusion> diffusions;
    private Set<ObservateurDeCapteurAsync> canaux;
    private int compteur;
    private boolean lock;
    private int pendingReading;
    private List<String> subSuit;

    /**
     * Algorithme de diffusion utilisé par défaut.
     */
    public static AlgoDiffusion algo = new DiffusionAtomique();

    /**
     * Constructeur du capteur.
     *
     * @param algorithmes Liste des algorithmes de diffusion disponibles.
     * @param suit Liste pour suivre l'historique des valeurs diffusées.
     */
    public CapteurImpl(List<AlgoDiffusion> algorithmes, List<String> suit) {
        this.compteur = 0;
        this.diffusions = algorithmes;
        this.canaux = new HashSet<>();
        algorithmes.forEach(a -> a.configure(this));
        this.subSuit = suit;
    }

    /**
     * Attache un canal au capteur.
     *
     * @param canal Le canal à attacher.
     * @throws NullPointerException si le canal est null.
     */
    @Override
    public void attach(ObservateurDeCapteurAsync canal) throws NullPointerException {
        if (canal == null) {
            throw new NullPointerException("Le canal ne doit pas être null");
        }
        this.canaux.add(canal);
        canal.setCapteur(this);
    }

    /**
     * Détache un canal du capteur.
     *
     * @param canal Le canal à détacher.
     */
    @Override
    public void dettach(ObservateurDeCapteurAsync canal) {
        if (canal == null) {
            throw new NullPointerException("Le canal ne doit pas être null");
        }
        this.canaux.remove(canal);
        canal.setCapteur(null);
    }

    /**
     * Retourne la valeur actuelle du capteur.
     *
     * @return La valeur du compteur.
     */
    @Override
    public Integer getValue(ObservateurDeCapteurAsync observateurAsync) {
        return this.compteur;
    }

    /**
     * Incrémente la valeur du capteur et déclenche l'exécution de l'algorithme de diffusion.
     */
    @Override
    public void tick() {
        this.compteur++;
        algo.execute();
    }

    /**
     * Verrouille le capteur pour empêcher les mises à jour concurrentes.
     */
    @Override
    public void lock() {
        this.lock = true;
    }

    /**
     * Déverrouille le capteur pour permettre les mises à jour.
     */
    @Override
    public void unlock() {
        this.lock = false;
    }

    /**
     * Vérifie si le capteur est verrouillé.
     *
     * @return true si le capteur est verrouillé, false sinon.
     */
    @Override
    public boolean isLock() {
        return lock;
    }

    /**
     * Retourne un itérateur sur les canaux observateurs du capteur.
     *
     * @return Un itérateur sur les canaux.
     */
    @Override
    public Iterator<ObservateurDeCapteurAsync> iterator() {
        return this.canaux.iterator();
    }

    /**
     * Retourne la liste des canaux observateurs associés au capteur.
     *
     * @return Une liste contenant les canaux.
     */
    @Override
    public List<ObservateurDeCapteurAsync> getCanaux() {
        return new ArrayList<>(canaux);
    }

    /**
     * Envoie une notification aux observateurs pour signaler une mise à jour de valeur.
     */
    @Override
    public synchronized void pushNotification() {
        this.pendingReading++;
        System.out.println("Notification envoyée. En attente : " + this.pendingReading);
    }

    /**
     * Met à jour le nombre de notifications en attente et enregistre la dernière valeur lue.
     *
     * @param afficheur L'afficheur qui a lu la valeur.
     */
    @Override
    public void readValue(ObservateurDeCapteur afficheur) {
        if (this.pendingReading > 0) {
            this.pendingReading--;
        }
        int lastValue = afficheur.lastValue();
        if (!subSuit.contains(String.valueOf(lastValue))) {
            subSuit.add(String.valueOf(lastValue));
        }
    }

    /**
     * Retourne le nombre de notifications en attente.
     *
     * @return Le nombre de notifications en attente.
     */
    @Override
    public int getPendingNotifications() {
        return this.pendingReading;
    }

    /**
     * Crée un service de diffusion et initialise les canaux de communication avec les afficheurs.
     *
     * @param executor  Le service d'exécution planifiée.
     * @param nbCanaux  Le nombre de canaux à créer.
     * @throws IllegalArgumentException si le nombre de canaux est inférieur à 1.
     */
    @Override
    public void createDiffusionService(ScheduledExecutorService executor, int nbCanaux) {
        if (nbCanaux < 1) {
            throw new IllegalArgumentException("Il doit avoir au moins un canal.");
        }
        for (int i = 1; i <= nbCanaux; i++) {
            Afficheur afficheur = new Afficheur("afficheur" + i);
            Canal canal = new Canal(executor, afficheur);
            this.attach(canal);
        }
    }
}
