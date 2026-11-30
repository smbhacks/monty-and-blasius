package io.github.smbhacks;

public class Blasius extends Dog {
    public Blasius() {
        super(
            new AttributeSettings() {{
                // rates
                hungerRate = 0.2;
                boredomRate = 0.7;
                energyRate = 0.8;
                barkRate = 0.8;
                affectionRate = 0.3;
                // thresholds
                hungerThreshold = 0.6;
                boredomThreshold = 0.7;
                energyThreshold = 0.3;
                barkThreshold = 0.4;
                affectionThreshold = 0.2;
            }}
        );
    }
    public void init() {
        super.init();
    }
    public void tick(long deltaMs) {
        updateAttributes(deltaMs);
        updateAngerLevel();
    }   
}
