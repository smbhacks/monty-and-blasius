package io.github.smbhacks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameEngine {
    public enum State {
        NOT_RUNNING,
        RUNNING
    }
    private Monty Monty = new Monty();
    private Blasius Blasius = new Blasius();
    private Dog selectedDog = Monty;
    private State state = State.NOT_RUNNING;
    private List<Item> inventory = new ArrayList<>();
    private final List<Action> actions = List.of(
        new WalkAction(),
        new FetchAction(),
        new PetAction(),
        new TrickAction(),
        new SleepAction()
    );

    public void startNewGame() {
        initAndStart();
    }
    public void loadGame() {
        initAndStart();
    }
    private void initAndStart() {
        inventory.clear();
        inventory.add(new DogFood());
        inventory.add(new DogFood());
        inventory.add(new DogFood());
        inventory.add(new Treat());
        inventory.add(new Treat());
        inventory.add(new Bone());
        inventory.add(new Bone());
        inventory.add(new ChewToy());
        Monty.init();
        Blasius.init();
        state = State.RUNNING;
    }
    public void tick(long deltaMs) {
        Monty.tick(deltaMs);
        Blasius.tick(deltaMs);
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
    public void useItem(Dog dog, Item item) {
        item.interact(dog);
        if(item.isConsumable()) {
            inventory.remove(item);
        }
    }    
}
