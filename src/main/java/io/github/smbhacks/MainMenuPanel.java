package io.github.smbhacks;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class MainMenuPanel extends JPanel 
{
    private final Color lightBlueColor = new Color(0xa0, 0xe4, 0xf1);
    private final Color darkGrayColor = new Color(0x40, 0x40, 0x40);

    public MainMenuPanel(Runnable newGameAction, Runnable loadGameAction, Runnable exitAction)
    {
        super(new GridBagLayout());
        setBackground(lightBlueColor);
        GridBagConstraints gbc = new GridBagConstraints();
        
        //title
        JLabel title = new JLabel("Monty and Blasius");
        title.setFont(new Font("Segoe UI", Font.PLAIN, 100));
        title.setForeground(Color.WHITE);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.anchor = GridBagConstraints.CENTER;
        add(title, gbc);

        gbc.insets = new Insets(15, 150, 15, 150);

        //buttons
        JButton newGameButton = new JButton("New Game");
        newGameButton.setFont(new Font("Segoe UI", Font.PLAIN, 50));
        newGameButton.setForeground(darkGrayColor);
        newGameButton.setFocusPainted(false);
        newGameButton.addActionListener(e -> newGameAction.run());
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(newGameButton, gbc);

        JButton loadGameButton = new JButton("Load Game");
        loadGameButton.setFont(new Font("Segoe UI", Font.PLAIN, 50));
        loadGameButton.setForeground(darkGrayColor);
        loadGameButton.setFocusPainted(false);
        loadGameButton.addActionListener(e -> loadGameAction.run());
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(loadGameButton, gbc);

        JButton exitButton = new JButton("Exit");
        exitButton.setFont(new Font("Segoe UI", Font.PLAIN, 50));
        exitButton.setForeground(darkGrayColor);
        exitButton.setFocusPainted(false);
        exitButton.addActionListener(e -> exitAction.run());
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(exitButton, gbc);        
    }
}
