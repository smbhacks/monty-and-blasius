package io.github.smbhacks;

public abstract class Item implements DogInteraction {
    private int cooldownMs;
    private String name;
    private boolean consumable;
    
    protected Item(String name, int cooldownMs, boolean consumable) {
        this.cooldownMs = cooldownMs;
        this.name = name;
        this.consumable = consumable;
    }
    public int getCooldownMs() {
        return cooldownMs;
    }
    public boolean isConsumable() {
        return consumable;
    }
    @Override 
    public String toString() {
        return name;
    }
}
