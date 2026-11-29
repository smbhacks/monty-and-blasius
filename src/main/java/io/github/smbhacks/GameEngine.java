package io.github.smbhacks;

public class GameEngine {
    public enum State {
        NOT_RUNNING,
        RUNNING
    }
    private Dog Monty = new Monty();
    private Dog Blasius = new Blasius();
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
    public void tick() {
        if(state == State.RUNNING) {
            System.out.println("Test");
        }
    }
    public State getState() {
        return state;
    }
    public AttributeLevels getMontyAttributeLevels() {
        return Monty.attributeLevels;
    }
    public AttributeLevels getBlasiusAttributeLevels() {
        return Blasius.attributeLevels;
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
