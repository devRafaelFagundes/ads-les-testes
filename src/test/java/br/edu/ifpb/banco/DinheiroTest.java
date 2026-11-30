package br.edu.ifpb.banco;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DinheiroTest {

    @Test
    public void deveriaSubtrairCinco(){
        Dinheiro dez = new Dinheiro(10);
        Dinheiro expected = new Dinheiro(5);
        Dinheiro result = dez.menos(5);
        assertEquals(expected.centavos(), result.centavos());
    }
    @Test
    public void deveriaSubtrairCincoPossicaoMemoria(){
        Dinheiro dez = new Dinheiro(10);
        Dinheiro expected = new Dinheiro(5);
        Dinheiro result = dez.menos(5);
        assertEquals(expected, result);
    }
}
