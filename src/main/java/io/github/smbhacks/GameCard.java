package io.github.smbhacks;

import java.awt.BorderLayout;

import javax.swing.JPanel;
import javax.swing.Timer;

public class GameCard extends JPanel implements Runnable {
    private AudioPlayer bgmPlayer = new AudioPlayer();
    private GameEngine gameEngine;
    private Dogs2dPanel gamePanel;
    private GameControlPanel controlPanel;
    private final long secondsInDay = 270;
    final long TARGET_FPS = 60;
    private long secondsLeft;

    public GameCard(GameEngine gameEngine) {
        setLayout(new BorderLayout());
        this.gameEngine = gameEngine;
        this.gamePanel = new Dogs2dPanel(gameEngine);
        this.controlPanel = new GameControlPanel(gameEngine);
        add(gamePanel, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.EAST);
    }
    public void startCardThread() {
        controlPanel.refreshInventory();
        Thread thread = new Thread(this);
        thread.start();
    }
    @Override
    public void run() {
        bgmPlayer.load("/audio/handthatrocksthecradle.wav");
        bgmPlayer.playOnce();
        secondsLeft = secondsInDay;
        controlPanel.updateStatusText("Seconds left: " + secondsInDay);
        Timer secondsTimer = new Timer(1000, e -> {
            secondsLeft--;
            controlPanel.updateStatusText("Seconds left: " + secondsLeft);
        });
        secondsTimer.start();
        long lastTimeMs = System.currentTimeMillis();
        while (gameEngine.getState() == GameEngine.State.RUNNING) {
            long nowMs = System.currentTimeMillis();
            long elapsedMs = nowMs - lastTimeMs;
            lastTimeMs = nowMs;
            gameEngine.tick(elapsedMs);
            gamePanel.repaint();
            controlPanel.updateAngerMeters(gameEngine.getMontyAnger(), gameEngine.getBlasiusAnger());
            long workTimeMs = System.currentTimeMillis() - nowMs;
            long sleepMs = 1000/TARGET_FPS - workTimeMs;            
            if (sleepMs > 0) {
                try {
                    Thread.sleep(sleepMs);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        bgmPlayer.stop();
    }    
}
