package io.github.smbhacks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Dog is abstract, so it's tested through Monty
public class DogTest {
    private static final double EPSILON = 1e-9;
    private Monty dog;

    @BeforeEach
    public void setUp() {
        dog = new Monty();
        dog.init();
    }

    @Test
    public void initSetsStartingLevels() {
        assertEquals(0.9, dog.getFullnessLevel(), EPSILON);
        assertEquals(0.1, dog.getBoredomLevel(), EPSILON);
        assertEquals(0.8, dog.getEnergyLevel(), EPSILON);
        assertEquals(0.0, dog.getBarkLevel(), EPSILON);
        assertEquals(0.9, dog.getAffectionLevel(), EPSILON);
    }

    @Test
    public void tickMovesLevelsInTheRightDirection() {
        dog.tick(10000);
        assertTrue(dog.getFullnessLevel() < 0.9);
        assertTrue(dog.getBoredomLevel() > 0.1);
        assertTrue(dog.getEnergyLevel() < 0.8);
        assertTrue(dog.getBarkLevel() > 0.0);
        assertTrue(dog.getAffectionLevel() < 0.9);
    }

    @Test
    public void levelsStayBetweenZeroAndOne() {
        dog.tick(100000000);
        assertEquals(0.0, dog.getFullnessLevel(), EPSILON);
        assertEquals(1.0, dog.getBoredomLevel(), EPSILON);
        assertEquals(0.0, dog.getEnergyLevel(), EPSILON);
        assertEquals(1.0, dog.getBarkLevel(), EPSILON);
        assertEquals(0.0, dog.getAffectionLevel(), EPSILON);
    }

    @Test
    public void rateMultiplierMakesLevelsChangeFaster() {
        Monty fastDog = new Monty();
        fastDog.init();
        fastDog.setRateMultiplier(2.0);

        dog.tick(10000);
        fastDog.tick(10000);

        double normalDrop = 0.9 - dog.getFullnessLevel();
        double fastDrop = 0.9 - fastDog.getFullnessLevel();
        assertEquals(2 * normalDrop, fastDrop, EPSILON);
    }

    @Test
    public void feedIncreasesFullnessButNotAboveOne() {
        dog.feed(0.05);
        assertEquals(0.95, dog.getFullnessLevel(), EPSILON);
        dog.feed(10.0);
        assertEquals(1.0, dog.getFullnessLevel(), EPSILON);
    }

    @Test
    public void entertainDecreasesBoredomButNotBelowZero() {
        dog.entertain(10.0);
        assertEquals(0.0, dog.getBoredomLevel(), EPSILON);
    }

    @Test
    public void angerIsLowAtStartAndMaxWhenNeglected() {
        dog.tick(0); // anger calculation
        assertTrue(dog.getAngerLevel() < 0.5);

        dog.tick(100000000);
        assertEquals(1.0, dog.getAngerLevel(), EPSILON);
    }
}
