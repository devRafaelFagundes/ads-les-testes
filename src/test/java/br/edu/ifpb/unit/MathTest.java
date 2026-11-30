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
    @Test
    public void testFatorialNumerosNegativos() {
        Math m = new Math();
        assertEquals(0, m.fatorial(-2));
        assertEquals(0, m.fatorial(-4));
        assertEquals(0, m.fatorial(-3));

    }

    @Test
    public void testFatorialComObjetos() {
        Math m = new Math();
        assertEquals(2, m.fatorial(new Integer(2)));
        assertEquals(1, m.fatorial(new Integer(1)));
        assertEquals(1, m.fatorial(new Integer(1)));
        assertEquals(6, m.fatorial(new Integer(3)));
    }

}

