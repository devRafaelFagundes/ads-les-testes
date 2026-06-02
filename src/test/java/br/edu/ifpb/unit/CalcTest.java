package br.edu.ifpb.unit;
//import static org.junit.Assert.*;

import br.edu.ifpb.Calculadora;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalcTest {

    @Test
    public void testSomar(){
        Calculadora c = new Calculadora();
        int result = c.somar(1, 2);
        int expected = 3;
        assertEquals(expected, result);
    }

    @Test
    public void testSomar1(){
        Calculadora c = new Calculadora();
        int result = c.somar(1, 2);
        int expected = 3;
        assertEquals(expected, result);
    }

    @Test
    public void testSomar2(){
        Calculadora c = new Calculadora();
        int result = c.somar(1, 2);
        int expected = 3;
        assertEquals(expected, result);
    }

}
