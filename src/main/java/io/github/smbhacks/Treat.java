package io.github.smbhacks;

public class Treat extends Item {
    public Treat() {
        super("Treat", 2000, true);
    }
    @Override
    public void interact(Dog dog) {
        dog.feed(0.2);
        dog.giveAffection(0.4);
        dog.giveEnergy(0.2);
        dog.calmDownFromBarking(1.0);
    }
}
