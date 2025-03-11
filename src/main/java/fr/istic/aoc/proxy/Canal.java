package fr.istic.aoc.proxy;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import fr.istic.aoc.capteur.Capteur;
import fr.istic.aoc.capteur.CapteurAsync;
import fr.istic.aoc.capteur.ObservateurDeCapteur;
import fr.istic.aoc.capteur.ObservateurDeCapteurAsync;
import fr.istic.aoc.mi.*;

/**
 * Représente un canal de communication asynchrone entre un capteur et un afficheur.
 * Il permet de relayer les mises à jour du capteur vers l'afficheur avec un délai aléatoire.
 */
public class Canal implements CapteurAsync, ObservateurDeCapteurAsync {
    
    /** Planificateur pour l'exécution différée des mises à jour. */
    private ScheduledExecutorService scheduler;
    
    /** Afficheur associé au canal. */
    private ObservateurDeCapteur afficheur;
    
    /** Capteur source des données. */
    private Capteur capteur;
    
    /** Copie locale de la valeur du capteur. */
    private int compteurCopy;
    
    /** Générateur de nombres aléatoires pour le délai d'exécution. */
    private Random random;
    
    /**
     * Constructeur du canal.
     * 
     * @param scheduler Planificateur des tâches asynchrones
     * @param afficheur Afficheur associé au canal
     */
    public Canal(ScheduledExecutorService scheduler, ObservateurDeCapteur afficheur) {
        this.scheduler = scheduler;
        this.afficheur = afficheur;
        this.afficheur.setCapteur(this);
        
        try {
            this.random = SecureRandom.getInstanceStrong();
        } catch (NoSuchAlgorithmException e) {
            // Gestion de l'exception en cas d'absence d'algorithme sécurisé
            System.out.println(e.getMessage());
        }
    }
    
    /**
     * Met à jour la valeur du capteur et programme l'affichage de la nouvelle valeur.
     * 
     * @param capteur Le capteur à mettre à jour
     * @return Un objet Future représentant la mise à jour
     */
    @Override
    public Future<Integer> update(Capteur capteur) {
        this.compteurCopy = capteur.getValue(this);
        scheduler.schedule(new Update(afficheur), random.nextInt(250), TimeUnit.MILLISECONDS);
        return null;
    }
    
    /**
     * Récupère la valeur du capteur de manière asynchrone.
     * 
     * @return Un Future contenant la valeur du capteur
     */
    @Override
    public Future<Integer> getValue() {
        return scheduler.schedule(new fr.istic.aoc.MI.GetValue(this), random.nextInt(1), TimeUnit.MILLISECONDS);
    }
    
    /**
     * Retourne le capteur associé au canal.
     * 
     * @return Le capteur actuel
     */
    @Override
    public Capteur getCapteur() {
        return capteur;
    }
    
    /**
     * Retourne la dernière valeur enregistrée par le canal.
     * 
     * @return La copie locale de la valeur du capteur
     */
    @Override
    public int getCurrentValue() {
        return compteurCopy;
    }
    
    /**
     * Définit le capteur associé au canal.
     * 
     * @param capteur Le capteur à associer
     */
    @Override
    public void setCapteur(Capteur capteur) {
        this.capteur = capteur;
    }
    
    /**
     * Retourne l'afficheur associé au canal.
     * 
     * @return L'afficheur actuel
     */
    @Override
    public ObservateurDeCapteur getAfficheur() {
        return this.afficheur;
    }
}
