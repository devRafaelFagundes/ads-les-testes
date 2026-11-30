package br.edu.ifpb.banco;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContaTest {

    @Test
    public void deveriaSaqueComValoresPositivos(){
        Conta conta = new Conta(1200);
        conta.sacar(200);
        int expected = 1000;
        int result = conta.saldo();
        assertEquals(expected, result);
    }
    @Test
    public void deveriaSaqueComValoresNegativos(){
        assertThrows(ValorInvalidoException.class, ()-> {
            Conta conta = new Conta(1200);
            conta.sacar(-200);
        });
    }
    @Test
    public void deveriaSaqueMaiorQueSaldo(){
        assertThrows(SaldoInsuficienteException.class,()->{
            Conta conta = new Conta(200);
            conta.sacar(1000);
//            int expected = -800;
//            int result = conta.saldo();
//            assertEquals(expected, result);
        });

    }
    @Test
    public void deveriaSaqueNulo(){
        assertThrows(IllegalArgumentException.class,()->{
            Conta conta = new Conta(200);
            conta.sacar(null);
        });

    }
}
