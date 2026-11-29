package io.github.smbhacks;

public abstract class Dog {
    // attributes
    private double hungerLevel;
    private double boredomLevel;
    private double energyLevel;
    private double barkLevel;
    private double affectionLevel;
    // how quickly these attributes deplete/replenish over time
    private final double hungerRate;
    private final double boredomRate;
    private final double energyRate;
    private final double barkRate;
    private final double affectionRate;

    public Dog(double hungerRate, double boredomRate, double energyRate, double barkRate, double affectionRate) {
        this.hungerRate = hungerRate;
        this.boredomRate = boredomRate;
        this.energyRate = energyRate;
        this.barkRate = barkRate;
        this.affectionRate = affectionRate;
    }

    protected void init() {
        hungerLevel = 0.1;
        boredomLevel = 0.1;
        energyLevel = 0.8;
        barkLevel = 0.0;
        affectionLevel = 0.1;
    }

    protected abstract String getState();
}
