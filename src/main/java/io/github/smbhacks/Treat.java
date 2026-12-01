package io.github.smbhacks;

public class Treat extends Item {
    public Treat() {
        super("Treat", 2000, true);
    }
    @Override
    public void interact(Dog dog) {
        dog.giveAffection(0.2);
        dog.feed(0.1);
        dog.calmDownFromBarking(0.1);
    }
}
