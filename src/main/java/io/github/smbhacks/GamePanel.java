package io.github.smbhacks;

import javax.swing.JPanel;

public class GamePanel extends JPanel {
    private GameEngine gameEngine;

    public GamePanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }
}
