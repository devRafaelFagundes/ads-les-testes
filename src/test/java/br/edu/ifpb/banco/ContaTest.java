package br.edu.ifpb.banco;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContaTest {
    //  sacar
    @Test
    public void testSacarComValorSuficiente(){
        Conta conta = new Conta(1000);
        conta.sacar(200);
        int saldo = conta.getSaldo();
        int expected = 800;
        assertEquals(expected, saldo);
    }
    @Test
    public void testSacarComValorInsuficiente(){
        assertThrows(SaldoInsucienteException.class, ()-> {
            Conta conta = new Conta(1000);
            conta.sacar(1200); // lançar uma exception
            int saldo = conta.getSaldo();
            int expected = -200;
            assertEquals(expected, saldo);
        });

    }
    @Test
    public void testSacarComValorNegativo(){
        assertThrows(SaqueNegativoException.class, ()-> {
            Conta conta = new Conta(1000);
            conta.sacar(-200);
        });
    }
    @Test
    public void testSacarComValorNulo(){
        assertThrows(IllegalArgumentException.class, ()-> {
            Conta conta = new Conta(1000);
            conta.sacar(null);
        });
    }
}
