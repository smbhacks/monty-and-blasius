package io.github.smbhacks;

public class PetAction extends Action {
    public PetAction() {
        super("Pet", "Petting", 4*1000);
    }
    @Override 
    public void interact(Dog dog) {
        dog.giveAffection(0.25);
        dog.calmDownFromBarking(0.05);
    }
}
