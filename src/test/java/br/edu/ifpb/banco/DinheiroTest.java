package br.edu.ifpb.banco;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

public class DinheiroTest {

    @Test
    public void testSubtrairValorPositivo(){
        Dinheiro dinheiro = new Dinheiro(1000);
        Dinheiro resultado = dinheiro.subtrair(500);
        Dinheiro esperado = new Dinheiro(500);
        assertEquals(esperado.valor(), resultado.valor());
    }
}
