package fr.istic.aoc.afficheur;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;

import fr.istic.aoc.capteur.CapteurAsync;
import fr.istic.aoc.capteur.CapteurImpl;
import fr.istic.aoc.capteur.ObserveurDeCapteur;
import fr.istic.aoc.strategy.DiffusionEpoque;

public class Afficheur implements ObserveurDeCapteur {

    private Set<String> set;
    private CapteurAsync canal;
    private String name;
    private int displayedValue;
    private List<Integer> observedValues;

    public Afficheur(String name) {
        this.name = name;
        this.set = new HashSet<>();
        this.observedValues = new ArrayList<>();
    }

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
    
    public List<Integer> getObservedValues(){
    	return this.observedValues;
    }

    /**
     * Permet d'afficher la valeur courante en fonction de l'algorithme de diffusion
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
     * Affiche la valeur courante et met à jour le capteur
     */
    private void print() {
        if (canal != null && canal.getCapteur() != null) {
            canal.getCapteur().readValue(this);
        } else {
            System.err.println("Erreur : canal ou capteur non initialisé !");
        }
    }

    public CapteurAsync getCanal() {
        return canal;
    }

    @Override
    public void setCapteur(CapteurAsync canal) {
        this.canal = canal;
    }

    @Override
    public int lastValue() {
        return displayedValue;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void describe() {
        String str = "Valeurs lues par " + name + " = [" + String.join(", ", set) + "]";
        System.out.println(str);
    }

    @Override
    public String toString() {
        return "Afficheur{" + "name='" + name + "', lastValue=" + displayedValue + "}";
    }
}
