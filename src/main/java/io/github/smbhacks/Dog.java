package io.github.smbhacks;

import java.io.Serializable;

public abstract class Dog implements Serializable {
    // attributes
    protected AttributeLevels attributeLevels = new AttributeLevels();
    private AttributeSettings attributeSettings;
    private double angerLevel = 0.5; // calculated from the attributes
    private double rateMultiplier = 1.0;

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
        attributeLevels.fullnessLevel = 0.9;
        attributeLevels.boredomLevel = 0.1;
        attributeLevels.energyLevel = 0.8;
        attributeLevels.barkLevel = 0.0;
        attributeLevels.affectionLevel = 0.9;
    }
    protected State getState()
    {
        if(attributeLevels.fullnessLevel < attributeSettings.hungerThreshold) {
            return State.HUNGRY;
        } else if(attributeLevels.boredomLevel > attributeSettings.boredomThreshold) {
            return State.BORED;
        } else if(attributeLevels.energyLevel < attributeSettings.energyThreshold) {
            return State.TIRED;
        } else if(attributeLevels.barkLevel > attributeSettings.barkThreshold) {
            return State.BARKING;
        } else if(attributeLevels.affectionLevel < attributeSettings.affectionThreshold) {
            return State.ACCEPTING_AFFECTION;
        } else {
            return State.NORMAL;
        }
    }
    private void clampAttributes() {
        attributeLevels.fullnessLevel = Clamp.clamp(attributeLevels.fullnessLevel, 0.0, 1.0);
        attributeLevels.boredomLevel = Clamp.clamp(attributeLevels.boredomLevel, 0.0, 1.0);
        attributeLevels.energyLevel = Clamp.clamp(attributeLevels.energyLevel, 0.0, 1.0);
        attributeLevels.barkLevel = Clamp.clamp(attributeLevels.barkLevel, 0.0, 1.0);
        attributeLevels.affectionLevel = Clamp.clamp(attributeLevels.affectionLevel, 0.0, 1.0);
    }
    protected void updateAttributes(long deltaMs) {
        double step = AttributeSettings.percentagePerMs * deltaMs * rateMultiplier;
        attributeLevels.fullnessLevel -= attributeSettings.hungerRate * step;
        attributeLevels.boredomLevel += attributeSettings.boredomRate * step;
        attributeLevels.energyLevel -= attributeSettings.energyRate * step;
        attributeLevels.barkLevel += attributeSettings.barkRate * step;
        attributeLevels.affectionLevel -= attributeSettings.affectionRate * step;
        clampAttributes();
    }
    protected void updateAngerLevel() {
        // if 3 stats are neglected this should be really high
        double sumLevels = 0.0;
        sumLevels += (1.0 - attributeLevels.affectionLevel);
        sumLevels += attributeLevels.barkLevel;
        sumLevels += attributeLevels.boredomLevel;
        sumLevels += (1.0 - attributeLevels.energyLevel);
        sumLevels += (1.0 - attributeLevels.fullnessLevel);
        angerLevel = Clamp.clamp(sumLevels / 3, 0.0, 1.0);
    }
    public void feed(double amount) {
        attributeLevels.fullnessLevel = Clamp.clamp(attributeLevels.fullnessLevel + amount, 0.0, 1.0);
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
        attributeLevels.affectionLevel = Clamp.clamp(attributeLevels.affectionLevel + amount, 0.0, 1.0);
    }
    public double getFullnessLevel() {
        return attributeLevels.fullnessLevel;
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
    public double getAngerLevel() {
        return angerLevel;
    }
    public void setRateMultiplier(double rateMultiplier) {
        this.rateMultiplier = rateMultiplier;
    }    
}
