package io.github.smbhacks;

public class Bone extends Item {
    public Bone() {
        super("Bone", 5000, true);
    }
    @Override
    public void interact(Dog dog) {
        dog.entertain(0.3);
        dog.calmDownFromBarking(0.3);
        dog.feed(0.1);
    }
}
