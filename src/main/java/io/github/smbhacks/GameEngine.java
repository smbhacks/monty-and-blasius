package io.github.smbhacks;

public class GameEngine {
    public enum State {
        NOT_RUNNING,
        RUNNING
    }
    private Monty Monty = new Monty();
    private Blasius Blasius = new Blasius();
    private Dog selectedDog;
    private State state = State.NOT_RUNNING;

    public void startNewGame() {
        initAndStart();
    }
    public void loadGame() {
        initAndStart();
    }
    private void initAndStart() {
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
    public void selectDog(String dogName) {
        if(dogName.equals("Monty")) {
            selectedDog = Monty;
        }
        if(dogName.equals("Blasius")) {
            selectedDog = Blasius;
        }
    }
}
