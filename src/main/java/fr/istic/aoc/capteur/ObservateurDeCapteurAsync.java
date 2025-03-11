package fr.istic.aoc.capteur;

import java.util.concurrent.Future;

/**
 * Interface représentant un observateur asynchrone de capteur.
 * Les implémentations de cette interface permettent de recevoir des mises à jour
 * de manière asynchrone lorsqu'un capteur change d'état.
 */
public interface ObservateurDeCapteurAsync {

    /**
     * Méthode utilisée par le capteur pour notifier l'observateur de manière asynchrone.
     *
     * @param capteur Le capteur à l'origine de la notification.
     * @return Un objet Future contenant la valeur mise à jour du capteur.
     */
    Future<Integer> update(Capteur capteur);

    /**
     * Associe cet observateur à un capteur donné.
     *
     * @param capteur Le capteur auquel cet observateur est rattaché.
     */
    void setCapteur(Capteur capteur);

    /**
     * Retourne l'afficheur associé à cet observateur.
     *
     * @return L'afficheur correspondant à cet observateur asynchrone.
     */
    ObservateurDeCapteur getAfficheur();
}
