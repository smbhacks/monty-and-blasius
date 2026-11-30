package io.github.smbhacks;

public final class Clamp {
    private Clamp(){};
    public static <T extends Comparable<? super T>> T clamp(T value, T inclusiveLow, T inclusiveHigh) {
        if (value.compareTo(inclusiveLow) < 0) {
            return inclusiveLow;
        }
        if (value.compareTo(inclusiveHigh) > 0) {
            return inclusiveHigh;
        }
        return value;
    }
}
