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

/**
 * Classe de test pour la classe {@link CapteurImpl}.
 * Elle permet de vérifier le bon fonctionnement des différents algorithmes de diffusion.
 */
public class CapteurTest {

    /** Service d'exécution planifiée pour simuler les mises à jour du capteur. */
    private ScheduledExecutorService scheduler;

    /** Instance du capteur utilisé pour les tests. */
    private CapteurImpl capteur;

    /**
     * Initialise les ressources avant chaque test.
     * Configure le capteur et son service de diffusion.
     */
    @BeforeEach
    void setUp() {
        // Initialisation du scheduler
        scheduler = Executors.newScheduledThreadPool(1);

        // Initialisation du Capteur avec un service de diffusion
        capteur = new CapteurImpl(new ArrayList<>(), new ArrayList<>());
        this.capteur.createDiffusionService(scheduler, 2);
    }

    /**
     * Nettoie les ressources après chaque test.
     * Arrête le scheduler pour éviter les fuites de threads.
     */
    @AfterEach
    void tearDown() {
        if (scheduler != null) {
            scheduler.shutdownNow();
        }
    }

    /**
     * Teste l'algorithme de diffusion atomique.
     * Vérifie que les valeurs observées suivent les règles de diffusion atomique.
     *
     * @throws InterruptedException En cas d'interruption pendant l'attente.
     */
    @Test
    void testDiffusionAtomique() throws InterruptedException {
        // Instanciation et configuration de l'algorithme de diffusion atomique
        AlgoDiffusion atomique = new DiffusionAtomique();
        capteur = new CapteurImpl(Arrays.asList(atomique), new ArrayList<>());
        atomique.configure(capteur);

        // Lancement du tick périodique
        scheduler.scheduleAtFixedRate(() -> capteur.tick(), 0, 100, TimeUnit.MILLISECONDS);

        // Attente pour que la diffusion ait lieu
        Thread.sleep(500);

        // Arrêt du scheduler
        scheduler.shutdownNow();
        scheduler.awaitTermination(1, TimeUnit.SECONDS);

        // Récupération des valeurs observées
        List<List<Integer>> valeursObservees = Utilities.collectObservedValues(capteur);

        // Vérification du respect des règles de diffusion atomique
        assertTrue(Utilities.checkAtomicDiffusion(valeursObservees), "Test échoué pour la diffusion atomique");
    }

    /**
     * Teste l'algorithme de diffusion séquentielle.
     * Vérifie que les valeurs observées suivent les règles de diffusion séquentielle.
     *
     * @throws InterruptedException En cas d'interruption pendant l'attente.
     */
    @Test
    void testDiffusionSequentielle() throws InterruptedException {
        // Instanciation et configuration de l'algorithme de diffusion séquentielle
        AlgoDiffusion sequentielle = new DiffusionSequentielle();
        capteur = new CapteurImpl(Arrays.asList(sequentielle), new ArrayList<>());
        sequentielle.configure(capteur);
 
        // Lancement du tick périodique
        scheduler.scheduleAtFixedRate(() -> capteur.tick(), 0, 100, TimeUnit.MILLISECONDS);
 
        // Attente pour que la diffusion ait lieu
        Thread.sleep(500);
 
        // Arrêt du scheduler
        scheduler.shutdownNow();
        scheduler.awaitTermination(1, TimeUnit.SECONDS);
 
        // Récupération des valeurs observées
        List<List<Integer>> valeursObservees = Utilities.collectObservedValues(capteur);
 
        // Vérification du respect des règles de diffusion séquentielle
        assertTrue(Utilities.checkSequentialDiffusion(valeursObservees), "Test échoué pour la diffusion séquentielle");
    }
 
    /**
     * Teste l'algorithme de diffusion époque.
     * Vérifie que les valeurs observées suivent les règles de diffusion époque.
     *
     * @throws InterruptedException En cas d'interruption pendant l'attente.
     */
    @Test
    void testDiffusionEpoque() throws InterruptedException {
        // Instanciation et configuration de l'algorithme de diffusion époque
        AlgoDiffusion epoque = new DiffusionEpoque();
        capteur = new CapteurImpl(Arrays.asList(epoque), new ArrayList<>());
        epoque.configure(capteur);
 
        // Lancement du tick périodique
        scheduler.scheduleAtFixedRate(() -> capteur.tick(), 0, 100, TimeUnit.MILLISECONDS);
 
        // Attente pour que la diffusion ait lieu
        Thread.sleep(500);
 
        // Arrêt du scheduler
        scheduler.shutdownNow();
        scheduler.awaitTermination(1, TimeUnit.SECONDS);
 
        // Récupération des valeurs observées
        List<List<Integer>> valeursObservees = Utilities.collectObservedValues(capteur);
 
        // Vérification du respect des règles de diffusion époque
        assertFalse(Utilities.checkEpoqueDiffusion(valeursObservees), "Test échoué pour la diffusion époque");
    }


}
