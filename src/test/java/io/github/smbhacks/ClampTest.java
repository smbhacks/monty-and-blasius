package io.github.smbhacks;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ClampTest {
    private static final double EPSILON = 1e-9;

    @Test
    public void valueInsideRangeIsUnchanged() {
        assertEquals(0.5, Clamp.clamp(0.5, 0.0, 1.0), EPSILON);
    }

    @Test
    public void valueBelowRangeReturnsLow() {
        assertEquals(0.0, Clamp.clamp(-0.3, 0.0, 1.0), EPSILON);
    }

    @Test
    public void valueAboveRangeReturnsHigh() {
        assertEquals(1.0, Clamp.clamp(1.7, 0.0, 1.0), EPSILON);
    }

    @Test
    public void boundariesAreInclusive() {
        assertEquals(0.0, Clamp.clamp(0.0, 0.0, 1.0), EPSILON);
        assertEquals(1.0, Clamp.clamp(1.0, 0.0, 1.0), EPSILON);
    }

    @Test
    public void worksWithIntegers() {
        int result = Clamp.clamp(15, 0, 10);
        assertEquals(10, result);
    }
}
