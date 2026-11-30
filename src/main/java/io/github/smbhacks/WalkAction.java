package io.github.smbhacks;

public class WalkAction extends Action {
    public WalkAction() {
        super("Walk", "Out on a walk", 20*1000);
    }
    @Override
    public void interact(Dog dog) {
        dog.entertain(0.7);
        dog.giveEnergy(-0.3);
        dog.calmDownFromBarking(0.4);
    }
}
