package io.github.smbhacks;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.CardLayout;
import java.io.IOException;

public class App extends JFrame
{
    private CardLayout cardLayout = new CardLayout();
    private GameEngine gameEngine = new GameEngine();
    private GameCard gameCard = new GameCard(gameEngine, this::showGameOver);
    private GameOverCard gameOverCard = new GameOverCard(this::startNewGame, () -> System.exit(0));
    private JPanel mainPanel = new JPanel(cardLayout);
    public App()
    {
        super("Monty and Blasius");
        setSize(1280, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JMenuItem miExit = new JMenuItem("Exit without saving");
        miExit.addActionListener(e -> System.exit(0));
        JMenuItem miSaveExit = new JMenuItem("Save & Exit");
        miSaveExit.addActionListener(e -> saveAndExit());
        JMenu mGame = new JMenu("Game");
        mGame.add(miExit);
        mGame.add(miSaveExit);        
        JMenuItem mAbout = new JMenuItem("About");
        JMenu mHelp = new JMenu("Help");
        mHelp.add(mAbout);
        JMenuBar mb = new JMenuBar();
        mb.add(mGame);
        mb.add(mHelp);
        setJMenuBar(mb);

        mainPanel.add(new MainMenuCard(
            this::startNewGame,
            this::loadGame,
            () -> System.exit(0)
        ), "MainMenu");
        mainPanel.add(gameCard, "Game");
        mainPanel.add(gameOverCard, "GameOver");
        cardLayout.show(mainPanel, "MainMenu");
        add(mainPanel);
    }
    private void startNewGame() {
        gameEngine.startNewGame();
        showGameCard();
    }
    private void loadGame() {
        if (!GameEngine.hasSaveFile()) {
            JOptionPane.showMessageDialog(this, "No save file found");
            return;
        }
        try {
            gameEngine.loadGame();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Could not load the save:\n" + e.getMessage());
            return;
        }
        showGameCard();
    }
    private void saveAndExit() {
        if (gameEngine.getState() == GameEngine.State.RUNNING) {
            gameCard.stopCardThread();
            try {
                gameEngine.saveGame();
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(this, "Could not save:\n" + e.getMessage());
                return;
            }
        }
        System.exit(0);
    }    
    private void showGameCard() {
        gameCard.startCardThread();
        cardLayout.show(mainPanel, "Game");
    }
    private void showGameOver() {
        try {
            GameEngine.deleteSaveFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        gameOverCard.showResult(gameEngine.getAngryDogName(), gameEngine.getDaysSurvived());
        cardLayout.show(mainPanel, "GameOver");
    }
    public static void main(String[] args)
    {
        App app = new App();
        app.setVisible(true);
    }
}
