package io.github.smbhacks;

public class DogFood extends Item {
    public DogFood() {
        super("Dog food", 5000, true);
    }
    @Override
    public void interact(Dog dog) {
        dog.feed(0.7);
        dog.giveEnergy(0.3);
        dog.calmDownFromBarking(0.6);
    }
}
