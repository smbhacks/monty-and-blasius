package io.github.smbhacks;

import java.awt.BorderLayout;

import javax.swing.JPanel;

public class GameCard extends JPanel implements Runnable {
    private AudioPlayer bgmPlayer = new AudioPlayer();
    private GameEngine gameEngine;
    private Dogs2dPanel gamePanel;
    private GameControlPanel controlPanel;

    public GameCard(GameEngine gameEngine) {
        setLayout(new BorderLayout());
        this.gameEngine = gameEngine;
        this.gamePanel = new Dogs2dPanel(gameEngine);
        this.controlPanel = new GameControlPanel(gameEngine);
        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.EAST);
    }
    public void startCardThread() {
        Thread thread = new Thread(this);
        thread.start();
    }
    @Override
    public void run() {
        bgmPlayer.load("/audio/handthatrocksthecradle.wav");
        bgmPlayer.playOnce();
        while (gameEngine.getState() == GameEngine.State.RUNNING) {
            gameEngine.tick();
            gamePanel.repaint();
            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        bgmPlayer.stop();
    }    
}
