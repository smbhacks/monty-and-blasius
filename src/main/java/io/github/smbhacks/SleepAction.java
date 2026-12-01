package io.github.smbhacks;

public class SleepAction extends Action {
    public SleepAction() {
        super("Sleep", "Sleeping", 12*1000);
    }
    @Override 
    public void interact(Dog dog) {
        dog.giveEnergy(0.7);
        dog.calmDownFromBarking(0.2);
        dog.feed(-0.05);
    }
}
