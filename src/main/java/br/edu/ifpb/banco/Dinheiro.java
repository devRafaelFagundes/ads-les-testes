package br.edu.ifpb.banco;

public class Dinheiro {
    //1 real equivalente a 100 centavos
    private int valor; //centavos

    public Dinheiro(int saldo) {
        this.valor = saldo;
    }
    public boolean maiorQue(int valor){
        return this.valor < valor;
    }
    public Dinheiro subtrair(int valor){
        return new Dinheiro(this.valor-valor);
    }

    public int valor() {
        return  this.valor;
    }
}
