package io.github.smbhacks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Item is abstract, so it's tested through its subclasses
public class ItemTest {
    private static final double EPSILON = 1e-9;
    private Monty dog;

    @BeforeEach
    public void setUp() {
        dog = new Monty();
        dog.init();
    }

    @Test
    public void toStringReturnsName() {
        assertEquals("Dog food", new DogFood().toString());
        assertEquals("Chew toy", new ChewToy().toString());
    }

    @Test
    public void onlyChewToyIsReusable() {
        assertTrue(new DogFood().isConsumable());
        assertTrue(new Treat().isConsumable());
        assertTrue(new Bone().isConsumable());
        assertFalse(new ChewToy().isConsumable());
    }

    @Test
    public void cooldownIsPositive() {
        assertTrue(new DogFood().getCooldownMs() > 0);
        assertTrue(new Treat().getCooldownMs() > 0);
    }

    @Test
    public void dogFoodIncreasesFullness() {
        dog.feed(-0.6); // fullness 0.9 -> 0.3, so +0.5 doesn't hit the 1.0 cap
        new DogFood().interact(dog);
        assertEquals(0.8, dog.getFullnessLevel(), EPSILON);
    }

    @Test
    public void treatIncreasesAffection() {
        dog.tick(100_000);
        double before = dog.getAffectionLevel();
        new Treat().interact(dog);
        assertTrue(dog.getAffectionLevel() > before);
    }

    @Test
    public void chewToyReducesBarking() {
        dog.tick(1_000_000);
        double before = dog.getBarkLevel();
        new ChewToy().interact(dog);
        assertTrue(dog.getBarkLevel() < before);
    }
}
