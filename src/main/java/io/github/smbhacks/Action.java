package io.github.smbhacks;

public abstract class Action implements DogInteraction {
    private String name;
    private String activityText;
    private int cooldownMs;

    public Action(String name, String activityText, int cooldownMs) {
        this.name = name;
        this.activityText = activityText;
        this.cooldownMs = cooldownMs;
    }
    public int getCooldownMs() {
        return cooldownMs;
    }    
    public String getActivityText() {
        return activityText;
    }
    @Override
    public String toString() {
        return name;
    }    
}
