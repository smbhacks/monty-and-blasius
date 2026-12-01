package io.github.smbhacks;

public class FetchAction extends Action {
    public FetchAction() {
        super("Fetch", "Playing fetch", 6*1000);
    }
    @Override 
    public void interact(Dog dog) {
        dog.entertain(0.4);
        dog.giveAffection(0.05);
        dog.giveEnergy(-0.15);
    }
}
