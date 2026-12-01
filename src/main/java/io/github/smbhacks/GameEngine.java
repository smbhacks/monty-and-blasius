package io.github.smbhacks;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameEngine implements Serializable {
    public enum State {
        NOT_RUNNING,
        RUNNING
    }
    private Monty Monty = new Monty();
    private Blasius Blasius = new Blasius();
    private Dog selectedDog = Monty;
    private volatile State state = State.NOT_RUNNING;
    private List<Item> inventory = new ArrayList<>();
    public static final long DAY_LENGTH_MS = 270 * 1000;
    public static final double RATE_INCREASE_PER_DAY = 0.05;
    private volatile int day = 1;
    private volatile long msLeftInDay = DAY_LENGTH_MS;    
    private final List<Action> actions = List.of(
        new WalkAction(),
        new FetchAction(),
        new PetAction(),
        new TrickAction(),
        new SleepAction()
    );
    public static final Path SAVE_PATH = Path.of(System.getProperty("user.home"), "monty-and-blasius.sav");

    public void startNewGame() {
        day = 1;
        initAndStart();
    }
    public void loadGame() throws IOException, ClassNotFoundException {
        GameEngine saved;
        try (ObjectInputStream in = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(SAVE_PATH)))) {
            saved = (GameEngine)in.readObject();
        };
        Monty = saved.Monty;
        Blasius = saved.Blasius;
        selectedDog = Monty;
        inventory = saved.inventory;
        day = saved.day;
        msLeftInDay = saved.msLeftInDay;
        state = State.RUNNING;
    }
    public void stop() {
        state = State.NOT_RUNNING;
    }
    private void initAndStart() {
        startDay();
        state = State.RUNNING;
    }
    private void startDay() {
        msLeftInDay = DAY_LENGTH_MS;
        double rateMultiplier = 1.0 + RATE_INCREASE_PER_DAY * (day - 1);
        Monty.setRateMultiplier(rateMultiplier);
        Blasius.setRateMultiplier(rateMultiplier);
        Monty.init();
        Blasius.init();
        fillInventory();
    }
    private void fillInventory() {
        inventory.clear();
        inventory.add(new DogFood());
        inventory.add(new DogFood());
        inventory.add(new DogFood());
        inventory.add(new Treat());
        inventory.add(new Treat());
        inventory.add(new Bone());
        inventory.add(new Bone());
        inventory.add(new ChewToy());
    }
    public void startNextDay() {
        day++;
        startDay();
    }   
    public void tick(long deltaMs) {
        Monty.tick(deltaMs);
        Blasius.tick(deltaMs);
        msLeftInDay -= deltaMs;
    }
    public boolean isDayOver() {
        return msLeftInDay <= 0;
    }
    public boolean isGameOver() {
        return Monty.getAngerLevel() >= 1.0 || Blasius.getAngerLevel() >= 1.0;
    }
    public String getAngryDogName() {
        return Monty.getAngerLevel() >= Blasius.getAngerLevel() ? "Monty" : "Blasius";
    }
    public int getDaysSurvived() {
        return day - 1; // the current day wasn't finished
    }
    public State getState() {
        return state;
    }
    public AttributeLevels getMontyAttributeLevels() {
        return Monty.attributeLevels;
    }
    public double getMontyAnger() {
        return Monty.getAngerLevel();
    }
    public AttributeLevels getBlasiusAttributeLevels() {
        return Blasius.attributeLevels;
    }
    public double getBlasiusAnger() {
        return Blasius.getAngerLevel();
    }
    public Dog getSelectedDog() {
        return selectedDog;
    }
    public void selectDog(String dogName) {
        if(dogName.equals("Monty")) {
            selectedDog = Monty;
        }
        if(dogName.equals("Blasius")) {
            selectedDog = Blasius;
        }
    }
    public List<Item> getInventory() {
        return Collections.unmodifiableList(inventory);
    }
    public List<Action> getActions() {
        return actions;
    }    
    public int getDay() {
        return day;
    }    
    public int getSecondsLeftInDay() {
        return (int)(msLeftInDay/1000.0);
    }    
    public void useItem(Dog dog, Item item) {
        item.interact(dog);
        if(item.isConsumable()) {
            inventory.remove(item);
        }
    }    
    public void saveGame() throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(SAVE_PATH)))) {
            out.writeObject(this);
        }
    }
    public static boolean hasSaveFile() {
        return Files.exists(SAVE_PATH);
    }
    public static void deleteSaveFile() throws IOException {
        Files.deleteIfExists(SAVE_PATH);
    }
}
