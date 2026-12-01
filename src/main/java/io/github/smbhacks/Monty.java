package io.github.smbhacks;

public class Monty extends Dog {
    public Monty() {
        super(makeSettings());
    }
    private static AttributeSettings makeSettings() {
        AttributeSettings settings = new AttributeSettings();
        // rates
        settings.hungerRate = 0.3;
        settings.boredomRate = 0.5;
        settings.energyRate = 0.2;
        settings.barkRate = 0.1;
        settings.affectionRate = 0.8;
        // thresholds
        settings.hungerThreshold = 0.3;
        settings.boredomThreshold = 0.4;
        settings.energyThreshold = 0.1;
        settings.barkThreshold = 0.7;
        settings.affectionThreshold = 0.7;
        return settings;
    }
    public void init() {
        super.init();
    }
    public void tick(long deltaMs) {
        updateAttributes(deltaMs);
        updateAngerLevel();
    }
}
