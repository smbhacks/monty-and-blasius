package io.github.smbhacks;

public class Blasius extends Dog {
    public Blasius() {
        super(makeSettings());
    }
    private static AttributeSettings makeSettings() {
        AttributeSettings settings = new AttributeSettings();
        // rates
        settings.hungerRate = 0.2;
        settings.boredomRate = 0.7;
        settings.energyRate = 0.8;
        settings.barkRate = 0.8;
        settings.affectionRate = 0.3;
        // thresholds
        settings.hungerThreshold = 0.6;
        settings.boredomThreshold = 0.7;
        settings.energyThreshold = 0.3;
        settings.barkThreshold = 0.4;
        settings.affectionThreshold = 0.2;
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
