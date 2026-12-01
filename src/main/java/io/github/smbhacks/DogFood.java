package io.github.smbhacks;

public class DogFood extends Item {
    public DogFood() {
        super("Dog food", 4000, true);
    }
    @Override
    public void interact(Dog dog) {
        dog.feed(0.5);
        dog.giveEnergy(0.1);
    }
}
