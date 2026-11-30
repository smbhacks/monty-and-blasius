package io.github.smbhacks;

public abstract class Item {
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
    public abstract void use(Dog dog);
    @Override 
    public String toString() {
        return name;
    }
}
