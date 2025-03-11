package fr.istic.aoc.capteur;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/**
 * Interface représentant un capteur capable de notifier des observateurs et de gérer un mécanisme de verrouillage.
 */
public interface Capteur {

    /**
     * Attache un observateur au capteur.
     *
     * @param observeur L'observateur à attacher.
     */
    void attach(ObserveurDeCapteurAsync observeur);

    /**
     * Détache un observateur du capteur.
     *
     * @param observeur L'observateur à détacher.
     */
    void dettach(ObserveurDeCapteurAsync observeur);

    /**
     * Retourne la valeur actuelle du capteur.
     *
     * @return La valeur actuelle du capteur.
     */
    Integer getValue();

    /**
     * Incrémente la valeur du capteur.
     */
    void tick();

    /**
     * Verrouille le capteur.
     */
    void lock();

    /**
     * Déverrouille le capteur afin que les mises à jour puissent être effectuées.
     */
    void unlock();

    /**
     * Indique si le capteur est verrouillé.
     *
     * @return true si le capteur est verrouillé, false sinon.
     */
    boolean isLock();

    /**
     * Retourne un itérateur sur les observateurs associés à ce capteur.
     *
     * @return Un itérateur sur les observateurs du capteur.
     */
    Iterator<ObserveurDeCapteurAsync> iterator();

    /**
     * Retourne la liste des canaux (observateurs asynchrones) associés à ce capteur.
     *
     * @return La liste des canaux liés à ce capteur.
     */
    List<ObserveurDeCapteurAsync> getCanaux();

    /**
     * Envoie une notification aux canaux pour afficher la valeur sur un Afficheur.
     */
    void pushNotification();

    /**
     * Met à jour le nombre de notifications en attente pour un afficheur donné.
     *
     * @param afficheur L'afficheur concerné par la mise à jour.
     */
    void readValue(ObserveurDeCapteur afficheur);

    /**
     * Retourne le nombre actuel de notifications en attente.
     *
     * @return Le nombre de notifications en attente.
     */
    int getPendingNotifications();

    /**
     * Crée un service de diffusion permettant de gérer la propagation des valeurs aux observateurs.
     *
     * @param executor  Le service d'exécution planifiée.
     * @param nbCanaux  Le nombre de canaux à gérer.
     */
    void createDiffusionService(ScheduledExecutorService executor, int nbCanaux);
}

