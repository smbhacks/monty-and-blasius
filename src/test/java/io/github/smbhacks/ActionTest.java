package io.github.smbhacks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ActionTest {
    private Monty dog;

    @BeforeEach
    public void setUp() {
        dog = new Monty();
        dog.init();
        dog.tick(100000);
    }

    @Test
    public void gettersReturnConstructorValues() {
        Action walk = new WalkAction();
        assertEquals("Walk", walk.toString());
        assertEquals("Out on a walk", walk.getActivityText());
        assertEquals(15_000, walk.getCooldownMs());
    }

    @Test
    public void walkReducesBoredomButCostsEnergy() {
        double boredomBefore = dog.getBoredomLevel();
        double energyBefore = dog.getEnergyLevel();
        new WalkAction().interact(dog);
        assertTrue(dog.getBoredomLevel() < boredomBefore);
        assertTrue(dog.getEnergyLevel() < energyBefore);
    }

    @Test
    public void sleepRestoresEnergy() {
        double before = dog.getEnergyLevel();
        new SleepAction().interact(dog);
        assertTrue(dog.getEnergyLevel() > before);
    }

    @Test
    public void petIncreasesAffection() {
        double before = dog.getAffectionLevel();
        new PetAction().interact(dog);
        assertTrue(dog.getAffectionLevel() > before);
    }

    @Test
    public void engineHasAllActions() {
        assertEquals(5, new GameEngine().getActions().size());
    }
}
