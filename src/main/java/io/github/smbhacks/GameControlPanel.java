package io.github.smbhacks;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.Timer;

public class GameControlPanel extends JPanel {
    private GameEngine gameEngine;
    private JLabel statusText = new JLabel();
    private JProgressBar montyAngerBar = makeAngerBar();
    private JProgressBar blasiusAngerBar = makeAngerBar();
    private List<JComponent> actionControls = new ArrayList<>();
    private JProgressBar cooldownBar = makeCooldownBar();
    private Timer cooldownTimer;
    private DefaultListModel<Item> inventoryItemModel = new DefaultListModel<>();

    public GameControlPanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
        setPreferredSize(new Dimension(300, 0));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        add(makeDogSelector());
        add(makeActionList());
        JList<Item> itemList = makeItemList();       
        JScrollPane itemScroll = new JScrollPane(itemList);
        itemScroll.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createTitledBorder("Inventory"),
            itemScroll.getBorder()
        ));
        itemList.setVisibleRowCount(10);
        itemScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, itemScroll.getPreferredSize().height));
        itemScroll.setAlignmentX(CENTER_ALIGNMENT);
        add(itemScroll);
        add(makeUseBtn(itemList, inventoryItemModel));
        add(cooldownBar);
        add(makeAngerMeters(montyAngerBar, blasiusAngerBar));
        add(Box.createVerticalGlue());
        statusText.setFont(new Font("Segoe UI", Font.PLAIN, 25));
        statusText.setAlignmentX(CENTER_ALIGNMENT);
        add(statusText);
    }
    private static JProgressBar makeAngerBar() {
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setStringPainted(true);
        bar.setFont(new Font("Segoe UI", Font.BOLD, 18));
        bar.setForeground(new Color(255, 0, 0));
        bar.setPreferredSize(new Dimension(0, 40));
        return bar;
    }    
    private JPanel makeAngerMeters(JProgressBar montyBar, JProgressBar blasiusBar) {
        JPanel metersPanel = new JPanel(new GridLayout(1, 2, 10, 0));
        metersPanel.setBorder(BorderFactory.createTitledBorder("Anger"));
        metersPanel.add(wrapWithTitle("Monty", montyBar));
        metersPanel.add(wrapWithTitle("Blasius", blasiusBar));
        metersPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, metersPanel.getPreferredSize().height));
        metersPanel.setAlignmentX(CENTER_ALIGNMENT);
        return metersPanel;
    }
    private JPanel wrapWithTitle(String title, JProgressBar bar) {
        JPanel panel = new JPanel(new GridLayout(1, 1));
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.add(bar);
        return panel;
    }
    private JComboBox<String> makeDogSelector() {
        JComboBox<String> dogSelect = new JComboBox<>(new String[] {"Monty", "Blasius"});
        dogSelect.setMaximumSize(new Dimension(Integer.MAX_VALUE, dogSelect.getPreferredSize().height));
        dogSelect.addActionListener(e -> {
            String choice = (String)dogSelect.getSelectedItem();
            gameEngine.selectDog(choice);
        });
        dogSelect.setAlignmentX(Component.CENTER_ALIGNMENT);
        return dogSelect;     
    } 
    private JPanel makeActionList() {
        JPanel actionsPanel = new JPanel(new GridLayout(0, 3, 5, 5));
        actionsPanel.setBorder(BorderFactory.createTitledBorder("Actions"));

        for (Action action : gameEngine.getActions()) {
            JButton button = new JButton(action.toString());
            button.addActionListener(e ->
                startAction(action.getActivityText(), action.getCooldownMs(), action::interact)
            );
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            actionControls.add(button);
            actionsPanel.add(button);
        }

        actionsPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, actionsPanel.getPreferredSize().height));
        actionsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        return actionsPanel;
    }
    private JProgressBar makeCooldownBar() {
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setStringPainted(true);
        bar.setString("Ready");
        bar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        bar.setAlignmentX(CENTER_ALIGNMENT);
        return bar;
    }
    private JButton makeUseBtn(JList<Item> itemList, DefaultListModel<Item> listModel) {
        JButton useButton = new JButton("Use");
        useButton.addActionListener(e -> {
            Item item = itemList.getSelectedValue();
            if (item == null) {
                return;
            }
            startAction("Using " + item, item.getCooldownMs(), dog -> gameEngine.useItem(dog, item));
        });
        useButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        actionControls.add(useButton);
        actionControls.add(itemList);
        return useButton;
    }   
    private void startAction(String name, int cooldownMs, Consumer<Dog> effect) {
        Dog dog = gameEngine.getSelectedDog();
        setActionControlsEnabled(false);
        long startMs = System.currentTimeMillis();
        cooldownBar.setValue(100);
        cooldownBar.setString(String.format("%s... %.1fs", name, cooldownMs / 1000.0));
        cooldownTimer = new Timer(16, e -> {
            long remainingMs = cooldownMs - (System.currentTimeMillis() - startMs);
            if (remainingMs <= 0) {
                cooldownTimer.stop();
                effect.accept(dog);
                refreshInventory();
                cooldownBar.setValue(0);
                cooldownBar.setString("Ready");
                setActionControlsEnabled(true);
                return;
            }
            cooldownBar.setValue((int)(100*remainingMs/cooldownMs));
            cooldownBar.setString(String.format("%s... %.1fs", name, remainingMs / 1000.0));
        });
        cooldownTimer.start();
    }    
    private void setActionControlsEnabled(boolean enabled) {
        for (JComponent control : actionControls) {
            control.setEnabled(enabled);
        }
    }    
    private JList<Item> makeItemList() {
        JList<Item> itemList = new JList<>(inventoryItemModel);
        itemList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        itemList.setAlignmentX(Component.CENTER_ALIGNMENT);
        return itemList;
    }
    public void refreshInventory() {
        inventoryItemModel.clear();
        for (Item item : gameEngine.getInventory()) {
            inventoryItemModel.addElement(item);
        }
    }    
    public void updateStatusText(String string) {
        statusText.setText(string);
    }
    public void updateAngerMeters(double montyAnger, double blasiusAnger) {
        if (gameEngine.getState() != GameEngine.State.RUNNING) {
            return;
        }
        montyAngerBar.setValue((int)Math.round(Clamp.clamp(montyAnger, 0.0, 1.0) * 100));
        blasiusAngerBar.setValue((int)Math.round(Clamp.clamp(blasiusAnger, 0.0, 1.0) * 100));
    }    
    public void resetForNewDay() {
        if (cooldownTimer != null) {
            cooldownTimer.stop();
        }
        cooldownBar.setValue(0);
        cooldownBar.setString("Ready");
        setActionControlsEnabled(true);
        refreshInventory();
    }    
}
