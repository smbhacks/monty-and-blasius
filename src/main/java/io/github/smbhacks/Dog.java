package io.github.smbhacks;

public abstract class Dog {
    // attributes
    protected AttributeLevels attributeLevels = new AttributeLevels();
    private AttributeSettings attributeSettings;
    private double angerLevel = 0.5; // calculated from the attributes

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
        this.attributeSettings.hungerRate = Clamp.clamp(attributeSettings.hungerRate * AttributeSettings.initRateMultiplier, 0.0, 1.0);
        this.attributeSettings.boredomRate = Clamp.clamp(attributeSettings.boredomRate * AttributeSettings.initRateMultiplier, 0.0, 1.0);
        this.attributeSettings.energyRate = Clamp.clamp(attributeSettings.energyRate * AttributeSettings.initRateMultiplier, 0.0, 1.0);
        this.attributeSettings.barkRate = Clamp.clamp(attributeSettings.barkRate * AttributeSettings.initRateMultiplier, 0.0, 1.0);
        this.attributeSettings.affectionRate = Clamp.clamp(attributeSettings.affectionRate * AttributeSettings.initRateMultiplier, 0.0, 1.0);
    }
    protected void init() {
        attributeLevels.hungerLevel = 0.1;
        attributeLevels.boredomLevel = 0.1;
        attributeLevels.energyLevel = 0.8;
        attributeLevels.barkLevel = 0.0;
        attributeLevels.affectionNeededLevel = 0.1;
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
        } else if(attributeLevels.affectionNeededLevel > attributeSettings.affectionThreshold) {
            return State.ACCEPTING_AFFECTION;
        } else {
            return State.NORMAL;
        }
    }
    private void clampAttributes() {
        attributeLevels.hungerLevel = Clamp.clamp(attributeLevels.hungerLevel, 0.0, 1.0);
        attributeLevels.boredomLevel = Clamp.clamp(attributeLevels.boredomLevel, 0.0, 1.0);
        attributeLevels.energyLevel = Clamp.clamp(attributeLevels.energyLevel, 0.0, 1.0);
        attributeLevels.barkLevel = Clamp.clamp(attributeLevels.barkLevel, 0.0, 1.0);
        attributeLevels.affectionNeededLevel = Clamp.clamp(attributeLevels.affectionNeededLevel, 0.0, 1.0);
    }
    protected void updateAttributes(long deltaMs) {
        attributeLevels.hungerLevel += attributeSettings.hungerRate * (AttributeSettings.percentagePerMs * deltaMs);
        attributeLevels.boredomLevel += attributeSettings.boredomRate * (AttributeSettings.percentagePerMs * deltaMs);
        attributeLevels.energyLevel -= attributeSettings.energyRate * (AttributeSettings.percentagePerMs * deltaMs);
        attributeLevels.barkLevel += attributeSettings.barkRate * (AttributeSettings.percentagePerMs * deltaMs);
        attributeLevels.affectionNeededLevel += attributeSettings.affectionRate * (AttributeSettings.percentagePerMs * deltaMs);
        clampAttributes();
    }
    protected void updateAngerLevel() {
        // if 3 stats are neglected this should be really high
        double sumLevels = 0.0;
        sumLevels += attributeLevels.affectionNeededLevel;
        sumLevels += attributeLevels.barkLevel;
        sumLevels += attributeLevels.boredomLevel;
        sumLevels += (1.0 - attributeLevels.energyLevel);
        sumLevels += attributeLevels.hungerLevel;
        angerLevel = Clamp.clamp(sumLevels / 3, 0.0, 1.0);
    }
    public void feed(double amount) {
        attributeLevels.hungerLevel = Clamp.clamp(attributeLevels.hungerLevel - amount, 0.0, 1.0);
    }
    public void entertain(double amount) {
        attributeLevels.boredomLevel = Clamp.clamp(attributeLevels.boredomLevel - amount, 0.0, 1.0);
    }
    public void giveEnergy(double amount) {
        attributeLevels.energyLevel = Clamp.clamp(attributeLevels.energyLevel + amount, 0.0, 1.0);
    }
    public void calmDownFromBarking(double amount) {
        attributeLevels.barkLevel = Clamp.clamp(attributeLevels.barkLevel - amount, 0.0, 1.0);
    }
    public void giveAffection(double amount) {
        attributeLevels.affectionNeededLevel = Clamp.clamp(attributeLevels.affectionNeededLevel - amount, 0.0, 1.0);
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
    public double getAffectionNeededLevel() {
        return attributeLevels.affectionNeededLevel;
    }
    public double getAngerLevel() {
        return angerLevel;
    }
}
