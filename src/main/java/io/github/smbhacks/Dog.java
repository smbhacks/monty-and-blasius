package io.github.smbhacks;

public abstract class Dog {
    // attributes
    private double hungerLevel;
    private double boredomLevel;
    private double energyLevel;
    private double barkLevel;
    private double affectionLevel;

    public static class AttributeSettings {
        // how quickly these attributes deplete/replenish over time
        public double hungerRate;
        public double boredomRate;
        public double energyRate;
        public double barkRate;
        public double affectionRate;
        // threshold values for each attribute that determine the dog's state
        public double hungerThreshold;
        public double boredomThreshold;
        public double energyThreshold;
        public double barkThreshold;
        public double affectionThreshold;
    }
    private AttributeSettings attributeSettings;

    public enum State {
        NORMAL,
        HUNGRY,
        BORED,
        TIRED,
        ACCEPTING_AFFECTION,
        BARKING
    }

    public Dog(AttributeSettings attributeSettings) {
        this.attributeSettings = attributeSettings;
    }

    protected void init() {
        hungerLevel = 0.1;
        boredomLevel = 0.1;
        energyLevel = 0.8;
        barkLevel = 0.0;
        affectionLevel = 0.1;
    }

    protected State getState()
    {
        if(hungerLevel > attributeSettings.hungerThreshold) {
            return State.HUNGRY;
        } else if(boredomLevel > attributeSettings.boredomThreshold) {
            return State.BORED;
        } else if(energyLevel < attributeSettings.energyThreshold) {
            return State.TIRED;
        } else if(barkLevel > attributeSettings.barkThreshold) {
            return State.BARKING;
        } else if(affectionLevel > attributeSettings.affectionThreshold) {
            return State.ACCEPTING_AFFECTION;
        } else {
            return State.NORMAL;
        }
    }
}
