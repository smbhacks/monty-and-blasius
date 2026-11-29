package io.github.smbhacks;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import java.awt.CardLayout;

public class App extends JFrame
{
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

        CardLayout cardLayout = new CardLayout();
        GameEngine gameEngine = new GameEngine();
        JPanel mainPanel = new JPanel(cardLayout);
        mainPanel.add(new MainMenuPanel(
            () -> {gameEngine.startNewGame();cardLayout.show(mainPanel, "Game");},
            () -> {gameEngine.loadGame(); cardLayout.show(mainPanel, "Game");},
            () -> System.exit(0)
        ), "MainMenu");
        mainPanel.add(new GamePanel(gameEngine), "Game");
        cardLayout.show(mainPanel, "MainMenu");
        add(mainPanel);
    }
    public static void main(String[] args)
    {
        App app = new App();
        app.setVisible(true);
    }
}
