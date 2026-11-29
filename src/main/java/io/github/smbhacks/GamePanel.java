package io.github.smbhacks;

import javax.swing.JPanel;

public class GamePanel extends JPanel implements Runnable {
    private GameEngine gameEngine;

    public GamePanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }
    public void tickEngine() {
        gameEngine.tick();
    }
    private void render() {
    }
    @Override
    public void run() {
        while (gameEngine.getState() == GameEngine.State.RUNNING) {
            tickEngine();
            render();
            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
