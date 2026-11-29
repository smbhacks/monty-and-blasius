package io.github.smbhacks;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import java.awt.CardLayout;

public class App extends JFrame
{
    private CardLayout cardLayout = new CardLayout();
    private GameEngine gameEngine = new GameEngine();
    private GameCard gameCard = new GameCard(gameEngine);
    private JPanel mainPanel = new JPanel(cardLayout);
    public App()
    {
        super("Monty and Blasius");
        setSize(1280, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JMenuItem miExit = new JMenuItem("Exit");
        miExit.addActionListener(e -> System.exit(0));
        JMenu mGame = new JMenu("Game");
        mGame.add(miExit);
        JMenuItem mAbout = new JMenuItem("About");
        JMenu mHelp = new JMenu("Help");
        mHelp.add(mAbout);
        JMenuBar mb = new JMenuBar();
        mb.add(mGame);
        mb.add(mHelp);
        setJMenuBar(mb);

        mainPanel.add(new MainMenuCard(
            this::switchToGameCard,
            () -> System.exit(0),
            () -> System.exit(0)
        ), "MainMenu");
        mainPanel.add(gameCard, "Game");
        cardLayout.show(mainPanel, "MainMenu");
        add(mainPanel);
    }
    private void switchToGameCard() {
        gameEngine.startNewGame();
        gameCard.startCardThread();
        cardLayout.show(mainPanel, "Game");
    }
    public static void main(String[] args)
    {
        App app = new App();
        app.setVisible(true);
    }
}
