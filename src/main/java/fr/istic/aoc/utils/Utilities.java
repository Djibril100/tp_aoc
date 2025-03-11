package fr.istic.aoc.utils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import fr.istic.aoc.capteur.Capteur;

/**
 * Classe utilitaire fournissant des méthodes de validation et de collecte
 * des valeurs observées pour différents algorithmes de diffusion.
 */
public class Utilities {
    
    /**
     * Vérifie si la diffusion atomique est respectée.
     * Chaque sous-liste doit être strictement croissante avec un incrément de 1,
     * et commencer par la valeur 1.
     * 
     * @param observedValues Liste des valeurs observées par les capteurs
     * @return true si la diffusion atomique est respectée, false sinon
     */
    public static boolean checkAtomicDiffusion(List<List<Integer>> observedValues) {
        for (List<Integer> values : observedValues) {
            if (values.isEmpty() || values.get(0) != 1) {
                return false;
            }
            for (int i = 0; i < values.size() - 1; i++) {
                if (values.get(i) + 1 != values.get(i + 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Vérifie si la diffusion séquentielle est respectée.
     * Les sous-listes doivent être croissantes et les valeurs
     * doivent être synchronisées entre les sous-listes.
     * 
     * @param observedValues Liste des valeurs observées par les capteurs
     * @return true si la diffusion séquentielle est respectée, false sinon
     */
    public static boolean checkSequentialDiffusion(List<List<Integer>> observedValues) {
        for (List<Integer> values : observedValues) {
            for (int i = 0; i < values.size() - 1; i++) {
                if (values.get(i) > values.get(i + 1)) {
                    return false;
                }
            }
        }
        for (int i = 0; i < observedValues.size() - 1; i++) {
            List<Integer> currentList = observedValues.get(i);
            List<Integer> nextList = observedValues.get(i + 1);
            for (int j = 0; j < Math.min(currentList.size(), nextList.size()); j++) {
                if (!Objects.equals(currentList.get(j), nextList.get(j))) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Vérifie si la diffusion par époque est respectée.
     * 
     * @param observedValues Liste des valeurs observées par les capteurs
     * @return true si la diffusion par époque est respectée, false sinon
     */
    public static boolean checkEpoqueDiffusion(List<List<Integer>> observedValues) {
        return false;
    }

    /**
     * Collecte les valeurs observées à partir des canaux du capteur.
     * 
     * @param capteur Le capteur dont les valeurs doivent être collectées
     * @return Une liste de listes contenant les valeurs observées par chaque canal
     */
    public static List<List<Integer>> collectObservedValues(Capteur capteur) {
        return capteur.getCanaux().parallelStream()
                .map(canal -> canal.getAfficheur().getObservedValues())
                .collect(Collectors.toList());
    }
}