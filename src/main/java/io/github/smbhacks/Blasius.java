package io.github.smbhacks;

public class Blasius extends Dog {
    public Blasius() {
        super(
            0.2,
            0.7, 
            0.8, 
            0.8, 
            0.3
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
