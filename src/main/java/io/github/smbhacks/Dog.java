package io.github.smbhacks;

public abstract class Dog {
    // attributes
    protected AttributeLevels attributeLevels = new AttributeLevels();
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
        attributeLevels.hungerLevel = 0.1;
        attributeLevels.boredomLevel = 0.1;
        attributeLevels.energyLevel = 0.8;
        attributeLevels.barkLevel = 0.0;
        attributeLevels.affectionLevel = 0.1;
    }
    protected State getState()
    {
        if(attributeLevels.hungerLevel > attributeSettings.hungerThreshold) {
            return State.HUNGRY;
        } else if(attributeLevels.boredomLevel > attributeSettings.boredomThreshold) {
            return State.BORED;
        } else if(attributeLevels.energyLevel < attributeSettings.energyThreshold) {
            return State.TIRED;
        } else if(attributeLevels.barkLevel > attributeSettings.barkThreshold) {
            return State.BARKING;
        } else if(attributeLevels.affectionLevel > attributeSettings.affectionThreshold) {
            return State.ACCEPTING_AFFECTION;
        } else {
            return State.NORMAL;
        }
    }
    protected void updateAttributes(long deltaMs) {

    }    
    public double getHungerLevel() {
        return attributeLevels.hungerLevel;
    }
    public double getBoredomLevel() {
        return attributeLevels.boredomLevel;
    }
    public double getEnergyLevel() {
        return attributeLevels.energyLevel;
    }
    public double getBarkLevel() {
        return attributeLevels.barkLevel;
    }
    public double getAffectionLevel() {
        return attributeLevels.affectionLevel;
    }
}
