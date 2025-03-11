package fr.istic.aoc;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.istic.aoc.capteur.CapteurImpl;
import fr.istic.aoc.strategy.AlgoDiffusion;
import fr.istic.aoc.strategy.DiffusionAtomique;
import fr.istic.aoc.strategy.DiffusionEpoque;
import fr.istic.aoc.strategy.DiffusionSequentielle;
import fr.istic.aoc.utils.Utilities;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class CapteurTest {

    private ScheduledExecutorService scheduler;
    private CapteurImpl capteur;

    @BeforeEach
    void setUp() {
        // Initialisation du scheduler
        scheduler = Executors.newScheduledThreadPool(1);

        // Initialisation du Capteur
        capteur = new CapteurImpl(new ArrayList<>(), new ArrayList<>());
        this.capteur.createDiffusionService(scheduler, 2);
    }

    @AfterEach
    void tearDown() {
        // Arrêt du scheduler
        if (scheduler != null) {
            scheduler.shutdownNow();
        }
    }

    @Test
    void testDiffusionAtomique() throws InterruptedException {
        // Instanciation de l'algorithme de diffusion atomique et injection dans le capteur
        AlgoDiffusion atomique = new DiffusionAtomique();
        capteur = new CapteurImpl(Arrays.asList(atomique), new ArrayList<>());
        atomique.configure(capteur);

        // Lancement du tick
        scheduler.scheduleAtFixedRate(() -> capteur.tick(), 0, 100, TimeUnit.MILLISECONDS);

        // Attente pour que la diffusion ait lieu
        Thread.sleep(500);

        // Arrêt du tick
        scheduler.shutdownNow();
        scheduler.awaitTermination(1, TimeUnit.SECONDS);

        List<List<Integer>> valeursObservees =  Utilities.collectObservedValues(capteur);

        // Comparaison des valeurs lues
        assertTrue(Utilities.checkAtomicDiffusion(valeursObservees), "Test échoué pour la diffusion atomique");
    }

    @Test
    void testDiffusionSequentielle() throws InterruptedException {
        // Instanciation de l'algorithme de diffusion séquentielle et injection dans le capteur
        AlgoDiffusion sequentielle = new DiffusionSequentielle();
        capteur = new CapteurImpl(Arrays.asList(sequentielle), new ArrayList<>());
        sequentielle.configure(capteur);

        // Lancement du tick
        scheduler.scheduleAtFixedRate(() -> capteur.tick(), 0, 100, TimeUnit.MILLISECONDS);

        // Attente pour que la diffusion ait lieu
        Thread.sleep(500);

        // Arrêt du tick
        scheduler.shutdownNow();
        scheduler.awaitTermination(1, TimeUnit.SECONDS);

        List<List<Integer>> valeursObservees =  Utilities.collectObservedValues(capteur);

        // Comparaison des valeurs lues
        assertTrue(Utilities.checkSequentialDiffusion(valeursObservees), "Test échoué pour la diffusion séquentielle");
    }

    @Test
    void testDiffusionEpoque() throws InterruptedException {
        // Instanciation de l'algorithme de diffusion époque et injection dans le capteur
        AlgoDiffusion epoque = new DiffusionEpoque();
        capteur = new CapteurImpl(Arrays.asList(epoque), new ArrayList<>());
        epoque.configure(capteur);

        // Lancement du tick
        scheduler.scheduleAtFixedRate(() -> capteur.tick(), 0, 100, TimeUnit.MILLISECONDS);

        // Attente pour que la diffusion ait lieu
        Thread.sleep(500);

        // Arrêt du tick
        scheduler.shutdownNow();
        scheduler.awaitTermination(1, TimeUnit.SECONDS);

        List<List<Integer>> valeursObservees =  Utilities.collectObservedValues(capteur);

        // Comparaison des valeurs lues
        assertFalse(Utilities.checkEpoqueDiffusion(valeursObservees), "Test échoué pour la diffusion époque");
    }
}