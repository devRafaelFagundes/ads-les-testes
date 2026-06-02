package br.edu.ifpb.banco;

public class Conta {
//    private int saldo; // dinheiro
    private Dinheiro saldo;
    public Conta(int saldo) {
        this.saldo  = new Dinheiro(saldo);
    }
    public void sacar(Integer valor) {
        if (valor == null)
            throw new IllegalArgumentException();
        if (valor <= 0){
            throw new SaqueNegativoException();
        }
        if(this.saldo.maiorQue(valor))
            throw new SaldoInsucienteException();
        this.saldo = this.saldo.subtrair(valor);
    }

    public int getSaldo() {
        return this.saldo.valor();
    }
}
