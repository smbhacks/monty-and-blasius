package io.github.smbhacks;

public class TrickAction extends Action {
    public TrickAction() {
        super("Trick", "Doing a trick", 3*1000);
    }
    @Override 
    public void interact(Dog dog) {
        dog.entertain(0.15);
        dog.giveAffection(0.1);
        dog.giveEnergy(-0.05);
    }
}
