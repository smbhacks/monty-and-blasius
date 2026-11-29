package io.github.smbhacks;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

public class GamePanel extends JPanel implements Runnable {
    private AudioPlayer bgmPlayer = new AudioPlayer();
    private GameEngine gameEngine;
    private static class MontyImages {
        static public BufferedImage normal;
    }
    private static class BlasiusImages {
        static public BufferedImage normal;
    }

    public GamePanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        setDoubleBuffered(true);
        loadResources();
    }
    private void loadResources() {
        try {
            MontyImages.normal = ResourceLoader.loadImage("/images/monty/normal.png");
            BlasiusImages.normal = ResourceLoader.loadImage("/images/blasius/normal.png");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public void run() {
        bgmPlayer.load("/audio/handthatrocksthecradle.wav");
        bgmPlayer.playOnce();
        while (gameEngine.getState() == GameEngine.State.RUNNING) {
            gameEngine.tick();
            repaint();
            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        bgmPlayer.stop();
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (gameEngine.getState() != GameEngine.State.RUNNING) {
            return;
        }
        Graphics2D g2 = (Graphics2D)g.create();
        g2.drawImage(MontyImages.normal, 2 * this.getWidth() / 10 - MontyImages.normal.getWidth() / 2, this.getHeight() - MontyImages.normal.getHeight(), null);
        g2.drawImage(BlasiusImages.normal, 5 * this.getWidth() / 10 - BlasiusImages.normal.getWidth() / 2, this.getHeight() - BlasiusImages.normal.getHeight(), null);
        g2.dispose();
    }
}
