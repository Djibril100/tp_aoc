package fr.istic.aoc.capteur;

import java.util.concurrent.Future;

public interface CapteurAsync {

    /**
     * @param capteur: origine de la valeur produite
     * @return la dernière valeur produite par le capteur
     * */
    Future<Integer> getValue();

    Capteur getCapteur();

    /**
     * @return la valeur copiée sur le canal
     * */
    int getCurrentValue();

}
