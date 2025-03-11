package fr.istic.aoc.afficheur;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;

import fr.istic.aoc.capteur.CapteurAsync;
import fr.istic.aoc.capteur.CapteurImpl;
import fr.istic.aoc.capteur.ObservateurDeCapteur;
import fr.istic.aoc.strategy.DiffusionEpoque;

/**
 * Classe représentant un afficheur observant un capteur asynchrone.
 * Cet afficheur est capable de recevoir et d'afficher les valeurs diffusées
 * par le capteur en fonction de l'algorithme de diffusion utilisé.
 */
public class Afficheur implements ObservateurDeCapteur {

    private Set<String> set;
    private CapteurAsync canal;
    private String name;
    private int displayedValue;
    private List<Integer> observedValues;

    /**
     * Constructeur de la classe Afficheur.
     *
     * @param name Le nom de l'afficheur.
     */
    public Afficheur(String name) {
        this.name = name;
        this.set = new HashSet<>();
        this.observedValues = new ArrayList<>();
    }

    /**
     * Met à jour l'afficheur avec la nouvelle valeur du capteur.
     *
     * @param canal Le capteur asynchrone qui envoie la mise à jour.
     */
    @Override
    public void update(CapteurAsync canal) {
        this.canal = canal;
        try {
            int currentValue = canal.getValue().get();
            observedValues.add(currentValue);
            displayOnBoard(currentValue);
        } catch (ExecutionException | InterruptedException e) {
            System.err.println("Erreur lors de la récupération de la valeur : " + e.getMessage());
        }
    }

    /**
     * Retourne la liste des valeurs observées par l'afficheur.
     *
     * @return Liste des valeurs observées.
     */
    public List<Integer> getObservedValues() {
        return this.observedValues;
    }

    /**
     * Affiche la valeur courante en fonction de l'algorithme de diffusion utilisé.
     *
     * @param currentValue La valeur actuelle du capteur.
     */
    private void displayOnBoard(int currentValue) {
        if (CapteurImpl.algo instanceof DiffusionEpoque) {
            System.out.println(name + ": " + displayedValue + " < " + currentValue + " = " + (displayedValue < currentValue));

            // Mise à jour de la valeur si elle est supérieure
            if (displayedValue < currentValue) {
                displayedValue = currentValue;
                set.add(String.valueOf(displayedValue));
                print();
            }
        } else {
            displayedValue = currentValue;
            print();
        }
    }

    /**
     * Affiche la valeur courante et met à jour le capteur.
     */
    private void print() {
        if (canal != null && canal.getCapteur() != null) {
            canal.getCapteur().readValue(this);
        } else {
            System.err.println("Erreur : canal ou capteur non initialisé !");
        }
    }

    /**
     * Retourne le canal de communication avec le capteur.
     *
     * @return Le canal de communication.
     */
    public CapteurAsync getCanal() {
        return canal;
    }

    /**
     * Définit le capteur associé à l'afficheur.
     *
     * @param canal Le capteur asynchrone.
     */
    @Override
    public void setCapteur(CapteurAsync canal) {
        this.canal = canal;
    }

    /**
     * Retourne la dernière valeur affichée par l'afficheur.
     *
     * @return La dernière valeur affichée.
     */
    @Override
    public int lastValue() {
        return displayedValue;
    }

    /**
     * Retourne le nom de l'afficheur.
     *
     * @return Le nom de l'afficheur.
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Affiche la liste des valeurs lues par l'afficheur.
     */
    @Override
    public void describe() {
        String str = "Valeurs lues par " + name + " = [" + String.join(", ", set) + "]";
        System.out.println(str);
    }

    /**
     * Retourne une représentation textuelle de l'afficheur.
     *
     * @return Une chaîne représentant l'afficheur.
     */
    @Override
    public String toString() {
        return "Afficheur{" + "name='" + name + "', lastValue=" + displayedValue + "}";
    }
}
