package io.github.smbhacks;

public class GameEngine {
    private Dog Monty = new Monty();
    private Dog Blasius = new Blasius();

    public void startNewGame() {
        init();
    }
    public void loadGame() {
        init();
    }

    private void init() {
        Monty.init();
        Blasius.init();
    }
}
