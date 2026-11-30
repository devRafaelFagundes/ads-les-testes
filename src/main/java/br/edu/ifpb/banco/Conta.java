package br.edu.ifpb.banco;

public class Conta {
//    private int saldo;
    private Dinheiro saldo;
    public Conta(int valor) {
        this.saldo = new Dinheiro(valor);
    }
    public void sacar(Integer valor) {
        if(valor ==null){
            throw new IllegalArgumentException();
        }
        if(valor <= 0){
            throw new ValorInvalidoException();
        }
        if (this.saldo.menorQue(valor)) {
            throw new SaldoInsuficienteException();
        }
        this.saldo = this.saldo.menos(valor);
    }
    public int saldo() {
        return this.saldo.centavos();
    }
}
