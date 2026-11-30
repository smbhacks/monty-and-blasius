package io.github.smbhacks;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import javax.swing.JPanel;

public class Dogs2dPanel extends JPanel {
    private GameEngine gameEngine;
    private int baseMontyX;
    private int baseBlasiusX;
    private int baseMontyY;
    private int baseBlasiusY;
    private static class MontyImages {
        static public BufferedImage normal;
    }
    private static class BlasiusImages {
        static public BufferedImage normal;
    }
    private static class IconImages {
        static public BufferedImage fullness;
        static public BufferedImage boredom;
        static public BufferedImage energy;
        static public BufferedImage bark;
        static public BufferedImage affection;
    }

    public Dogs2dPanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        setDoubleBuffered(true);
        loadResources();
    }
    private void loadResources() {
        try {
            MontyImages.normal = ResourceLoader.loadImage("/images/monty/normal.png");
            BlasiusImages.normal = ResourceLoader.loadImage("/images/blasius/normal.png");
            IconImages.fullness = ResourceLoader.loadImage("/images/icons/fullness.png");
            IconImages.boredom = ResourceLoader.loadImage("/images/icons/boredom.png");
            IconImages.energy = ResourceLoader.loadImage("/images/icons/energy.png");
            IconImages.bark = ResourceLoader.loadImage("/images/icons/bark.png");
            IconImages.affection = ResourceLoader.loadImage("/images/icons/affection.png");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (gameEngine.getState() != GameEngine.State.RUNNING) {
            return;
        }
        Graphics2D g2 = (Graphics2D)g.create();

        baseMontyX = 1 * this.getWidth() / 4 - MontyImages.normal.getWidth() / 2;
        baseBlasiusX = 3 * this.getWidth() / 4 - BlasiusImages.normal.getWidth() / 2;
        baseMontyY = this.getHeight() - MontyImages.normal.getHeight();
        baseBlasiusY = this.getHeight() - BlasiusImages.normal.getHeight();

        drawBothAttributeBars(g2);
        // for now draw dogs like this
        g2.drawImage(MontyImages.normal, baseMontyX, baseMontyY, null);
        g2.drawImage(BlasiusImages.normal, baseBlasiusX, baseBlasiusY, null);
        g2.dispose();
    }
    private void drawBothAttributeBars(Graphics2D g2) {
        AttributeLevels montyLevels = gameEngine.getMontyAttributeLevels();
        AttributeLevels blasiusLevels = gameEngine.getBlasiusAttributeLevels();
        int barWidth = 200;
        int barHeight = 16;
        int barSpacing = 5;
        g2.setColor(new Color(0, 0, 0));
        drawAttributeBars(g2, baseMontyX + MontyImages.normal.getWidth() / 2 - barWidth / 2, baseMontyY - 5 * (barHeight + barSpacing) + 25, barWidth, barHeight, barSpacing, montyLevels);
        drawAttributeBars(g2, baseBlasiusX + BlasiusImages.normal.getWidth() / 2 - barWidth / 2, baseBlasiusY - 5 * (barHeight + barSpacing) + 25, barWidth, barHeight, barSpacing, blasiusLevels);
    }
    private void drawAttributeBars(Graphics2D g2, int x, int y, int width, int height, int barSpacing, AttributeLevels levels) {
        drawStatusBar(g2, x, y, width, height, levels.fullnessLevel, true);
        g2.drawImage(IconImages.fullness, x + width + 5, y, null);
        drawStatusBar(g2, x, y + 1*height + 1*barSpacing, width, height, levels.energyLevel, true);
        g2.drawImage(IconImages.energy, x + width + 5, y + 1*height + 1*barSpacing, null);
        drawStatusBar(g2, x, y + 2*height + 2*barSpacing, width, height, levels.affectionLevel, true);
        g2.drawImage(IconImages.affection, x + width + 5, y + 2*height + 2*barSpacing, null);
        drawStatusBar(g2, x, y + 3*height + 3*barSpacing, width, height, levels.barkLevel, false);
        g2.drawImage(IconImages.bark, x + width + 5, y + 3*height + 3*barSpacing, null);
        drawStatusBar(g2, x, y + 4*height + 4*barSpacing, width, height, levels.boredomLevel, false);
        g2.drawImage(IconImages.boredom, x + width + 5, y + 4*height + 4*barSpacing, null);
    }
    private void drawStatusBar(Graphics2D g2, int x, int y, int width, int height, double level, boolean drawAsGreen) {
        if(drawAsGreen) {
            g2.setColor(new Color(0, 200, 0));
        } else {
            g2.setColor(new Color(200, 0, 0));
        }
        g2.fillRect(x, y, (int)(width * level), height);
        g2.setColor(new Color(0, 0, 0));
        g2.drawRect(x, y, width, height);
    }
}
