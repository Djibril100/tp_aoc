package fr.istic.aoc.capteur;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

public interface Capteur {

    /**
     * Attache un observateur à ce capteur.
     * @param observeur : L'observateur de type ObserveurDeCapteurAsync à ajouter.
     */
    void attach(ObservateurDeCapteurAsync observeur);

    /**
     * Retire un observateur de ce capteur.
     * @param observeur : L'observateur de type ObserveurDeCapteurAsync à retirer.
     */
    void dettach(ObservateurDeCapteurAsync observeur);

    /**
     * Retourne la valeur actuelle du capteur.
     * @param observeur : L'observateur de type ObserveurDeCapteurAsync pour lequel la valeur est demandée.
     * @return La valeur actuelle du capteur.
     */
    Integer getValue(ObservateurDeCapteurAsync observeur);

    /**
     * Méthode de mise à jour (mutateur) de la valeur du capteur.
     */
    void tick();

    /**
     * Verrouille le capteur afin d'empêcher d'autres actions.
     */
    void lock();

    /**
     * Déverrouille le capteur pour permettre l'exécution des actions suivantes.
     */
    void unlock();

    /**
     * Vérifie si le capteur est verrouillé.
     * @return true si le capteur est verrouillé, false sinon.
     */
    boolean isLock();

    /**
     * Retourne un itérateur sur les canaux d'observateurs liés à ce capteur.
     * @return Un itérateur sur les observateurs (canaux) associés à ce capteur.
     */
    Iterator<ObservateurDeCapteurAsync> iterator();

    /**
     * Retourne la liste des canaux (observateurs) liés à ce capteur.
     * @return Une liste des observateurs (canaux) associés à ce capteur.
     */
    List<ObservateurDeCapteurAsync> getCanaux();

    /**
     * Soumet une notification aux canaux afin d'afficher la valeur sur un afficheur.
     */
    void pushNotification();

    /**
     * Met à jour le nombre de notifications en attente pour un afficheur.
     * @param afficheur : L'afficheur pour lequel le nombre de notifications est mis à jour.
     */
    void readValue(ObservateurDeCapteur afficheur);

    /**
     * Retourne le nombre actuel de notifications en attente.
     * @return Le nombre de notifications en attente.
     */
    int getPendingNotifications();

    /**
     * Crée un service de diffusion planifié.
     * @param executor : Le service exécutant les tâches planifiées.
     * @param nbCanaux : Le nombre de canaux (observateurs) à gérer.
     */
    void createDiffusionService(ScheduledExecutorService executor, int nbCanaux);

}
