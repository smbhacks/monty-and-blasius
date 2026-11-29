package io.github.smbhacks;

public class Monty extends Dog {
    public Monty() {
        super(
            0.7,
            0.5, 
            0.2, 
            0.1, 
            0.8
        );
    }

    public void init() {
        super.init();
    }

    @Override
    protected String getState() {
        return "normal";
    }
}
