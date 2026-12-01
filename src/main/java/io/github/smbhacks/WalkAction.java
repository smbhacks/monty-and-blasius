package io.github.smbhacks;

public class WalkAction extends Action {
    public WalkAction() {
        super("Walk", "Out on a walk", 15*1000);
    }
    @Override
    public void interact(Dog dog) {
        dog.entertain(0.8);
        dog.calmDownFromBarking(0.4);
        dog.giveEnergy(-0.2);
        dog.feed(-0.1);
    }
}
