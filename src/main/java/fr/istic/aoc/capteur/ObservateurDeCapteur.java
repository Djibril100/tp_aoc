package fr.istic.aoc.capteur;

import java.util.List;

public interface ObservateurDeCapteur{

    /**
     * utiliser pour recevoir un message de son Capteur
     *
     * @param canal: sujet this est rattaché
     * */
    void update(CapteurAsync canal);

    /**
     * set canal comme sujet courant
     *
     * @param canal : sujet courrant
     * */
    void setCapteur(CapteurAsync canal);

    /**
     * @return la dernière valeur lue par l'afficheur
     * */
    int lastValue();

    /**
     * @return le nom de l'afficheur  (utilisé pour le debbogage)
     * */
    String getName();

    /*
     * décrit l'état de l'observateur
     **/
    void describe();

    public List<Integer> getObservedValues();


}
