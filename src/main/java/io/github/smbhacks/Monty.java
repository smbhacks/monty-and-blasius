package io.github.smbhacks;

public class Monty extends Dog {
    public Monty() {
        super(
            new AttributeSettings() {{
                // rates
                hungerRate = 0.3;
                boredomRate = 0.5;
                energyRate = 0.2;
                barkRate = 0.1;
                affectionRate = 0.8;
                // thresholds
                hungerThreshold = 0.7;
                boredomThreshold = 0.4;
                energyThreshold = 0.1;
                barkThreshold = 0.7;
                affectionThreshold = 0.3;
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
