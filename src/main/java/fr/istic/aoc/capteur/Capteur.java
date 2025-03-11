package fr.istic.aoc.capteur;


import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

public interface Capteur {

    /**
     * attach an observer to this
     * @param observeur
     * */
    void attach(ObservateurDeCapteurAsync observeur);

    /**
     * remove an observer to this
     * @param observeur
     * */
    void dettach(ObservateurDeCapteurAsync observeur);

    /**
     * @return the current value of capteur
     * */
    Integer getValue(ObservateurDeCapteurAsync observateur);



    /**
     * mutator on capteur value
     * */
    void tick();

    /**
     * lock the capteur
     * */
    void lock();

    /**
     * unlock the capteur in order that mutator can operate
     * */
    void unlock();

    /**
     * @return true if capteur is look, false otherwise
     * */
    boolean isLock();

    /**
     * @return iterator on canal observer linked to this capteur
     * */
    Iterator<ObservateurDeCapteurAsync> iterator();

    List<ObservateurDeCapteurAsync> getCanaux();

    /**
     * submit notification to canal for displaying value on Afficheur
     * */
    void pushNotification();

    /**
     * update number of pending notifications
     * */
    void readValue(ObservateurDeCapteur afficheur);

    /**
     * @return current numbers of pending notifications
     * */
    int getPendingNotifications();

    /***
     *
     * */
    void createDiffusionService(ScheduledExecutorService executor, int nbCanaux);

}