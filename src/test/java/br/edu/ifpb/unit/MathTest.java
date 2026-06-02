package br.edu.ifpb.unit;

import br.edu.ifpb.Math;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MathTest {
    @Test
    public void testFatorial() {
        Math m = new Math();
        assertEquals(2, m.fatorial(2));
        assertEquals(1, m.fatorial(0));
        assertEquals(1, m.fatorial(1));
        assertEquals(6, m.fatorial(3));
    }
}
