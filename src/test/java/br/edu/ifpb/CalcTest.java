package br.edu.ifpb;
import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;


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
