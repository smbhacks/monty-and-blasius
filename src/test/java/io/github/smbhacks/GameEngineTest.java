package io.github.smbhacks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// these tests never call saveGame/loadGame, so the real save file isn't touched
public class GameEngineTest {
    private GameEngine engine;

    @BeforeEach
    public void setUp() {
        engine = new GameEngine();
        engine.startNewGame();
    }

    @Test
    public void newGameStartsOnDayOneWithFullInventory() {
        assertEquals(GameEngine.State.RUNNING, engine.getState());
        assertEquals(1, engine.getDay());
        assertEquals(0, engine.getDaysSurvived());
        assertEquals(8, engine.getInventory().size());
        assertFalse(engine.isDayOver());
        assertFalse(engine.isGameOver());
    }

    @Test
    public void dayIsOverAfterDayLengthPasses() {
        engine.tick(GameEngine.DAY_LENGTH_MS - 1);
        assertFalse(engine.isDayOver());
        engine.tick(1);
        assertTrue(engine.isDayOver());
    }

    @Test
    public void nextDayIncrementsDayAndRefillsInventory() {
        engine.useItem(engine.getSelectedDog(), engine.getInventory().get(0));
        engine.startNextDay();

        assertEquals(2, engine.getDay());
        assertEquals(1, engine.getDaysSurvived());
        assertEquals(8, engine.getInventory().size());
        assertFalse(engine.isDayOver());
    }

    @Test
    public void selectDogChangesSelectedDog() {
        engine.selectDog("Blasius");
        assertTrue(engine.getSelectedDog() instanceof Blasius);
        engine.selectDog("Monty");
        assertTrue(engine.getSelectedDog() instanceof Monty);
    }

    @Test
    public void gameIsOverWhenDogsAreNeglected() {
        engine.tick(100000000);
        assertTrue(engine.isGameOver());
    }

    @Test
    public void stopSetsStateToNotRunning() {
        engine.stop();
        assertEquals(GameEngine.State.NOT_RUNNING, engine.getState());
    }
}
