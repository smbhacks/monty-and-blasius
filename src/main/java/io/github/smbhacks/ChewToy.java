package io.github.smbhacks;

// reusable, so it stays in the inventory after use
public class ChewToy extends Item {
    public ChewToy() {
        super("Chew toy", 6000, false);
    }
    @Override
    public void interact(Dog dog) {
        dog.calmDownFromBarking(0.25);
        dog.entertain(0.1);
    }
}
