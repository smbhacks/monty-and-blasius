package io.github.smbhacks;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class GameOverCard extends JPanel {
    private final Color redColor = new Color(0xc0, 0x40, 0x40);
    private final Color darkGrayColor = new Color(0x40, 0x40, 0x40);
    private JLabel reasonLabel = new JLabel();
    private JLabel daysLabel = new JLabel();

    public GameOverCard(Runnable retryAction, Runnable exitAction) {
        super(new GridBagLayout());
        setBackground(redColor);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.CENTER;

        JLabel title = new JLabel("Game Over");
        title.setFont(new Font("Segoe UI", Font.PLAIN, 100));
        title.setForeground(Color.WHITE);
        gbc.gridy = 0;
        add(title, gbc);

        reasonLabel.setFont(new Font("Segoe UI", Font.PLAIN, 35));
        reasonLabel.setForeground(Color.WHITE);
        gbc.gridy = 1;
        add(reasonLabel, gbc);

        daysLabel.setFont(new Font("Segoe UI", Font.PLAIN, 50));
        daysLabel.setForeground(Color.WHITE);
        gbc.gridy = 2;
        gbc.insets = new Insets(10, 0, 30, 0);
        add(daysLabel, gbc);

        gbc.insets = new Insets(15, 150, 15, 150);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridy = 3;
        add(makeButton("Retry", retryAction), gbc);
        gbc.gridy = 4;
        add(makeButton("Exit", exitAction), gbc);
    }
    private JButton makeButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.PLAIN, 50));
        button.setForeground(darkGrayColor);
        button.setFocusPainted(false);
        button.addActionListener(e -> action.run());
        return button;
    }
    public void showResult(String angryDogName, int daysSurvived) {
        reasonLabel.setText(angryDogName + " got too angry!");
        daysLabel.setText("Days survived: " + daysSurvived);
    }
}
