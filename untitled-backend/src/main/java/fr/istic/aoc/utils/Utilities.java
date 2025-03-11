package fr.istic.aoc.utils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import fr.istic.aoc.capteur.Capteur;

public class Utilities {
	
	 public static boolean checkAtomicDiffusion(List<List<Integer>> observedValues) {
         for (List<Integer> values : observedValues) {
             // vérifie si chaque sous-liste est vide ou si son premier élément n'est pas 1.
             if (values.isEmpty() || values.get(0) != 1) {
                 return false;
             }
             // vérifie si chaque sous-liste est strictement croissante avec un incrément de 1.
             for (int i = 0; i < values.size() - 1; i++) {
                 // Chaque élément doit être exactement 1 de moins que l'élément suivant.
                 if (values.get(i) + 1 != values.get(i + 1)) {
                     return false;
                 }
             }
         }
         return true;
     }

     public static boolean checkSequentialDiffusion(List<List<Integer>> observedValues) {
         // vérifie que chaque sous-liste est croissante
         for (List<Integer> values : observedValues) {
             for (int i = 0; i < values.size() - 1; i++) {
                 if (values.get(i) > values.get(i + 1) ) {
                     return false;
                 }
             }
         }
         // vérifie que les éléments de chaque niveau sont identiques entre les sous-listes
         for (int i = 0; i < observedValues.size() - 1; i++) {
             List<Integer> currentList = observedValues.get(i);
             List<Integer> nextList = observedValues.get(i + 1);
             for (int j = 0; j < Math.min(currentList.size(), nextList.size()); j++) {
                 if (!Objects.equals(currentList.get(j) , nextList.get(j) )) {
                     return false;
                 }
             }
         }
         return true;
     }


     public static boolean checkEpoqueDiffusion(List<List<Integer>> observedValues) {
         return false;
     }

     public static List<List<Integer>> collectObservedValues(Capteur capteur) {
         return capteur.getCanaux().parallelStream()
                 .map(canal -> canal.getAfficheur().getObservedValues())
                 .collect(Collectors.toList());
     }

}
