package io.github.smbhacks;

import java.io.Serializable;

public class AttributeSettings implements Serializable {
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
    // how much percentage should increase for every Ms with a rate of 1.0
    // with 270 seconds, this means a rate of 1.0 fills a level up 10 times in an ingame day
    public static double percentagePerMs = 1D/27000;
    // multiplies initial rates in Dog constructor with this for tuning
    public static double initRateMultiplier = 0.3;
}