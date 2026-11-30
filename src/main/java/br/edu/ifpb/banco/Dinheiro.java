package br.edu.ifpb.banco;

import java.util.Objects;

public class Dinheiro {

    private int centavos;

    public Dinheiro(int valor) {
        this.centavos = valor;
    }
    public boolean menorQue(Integer valor){
        return this.centavos < valor;
    }

    public Dinheiro menos(int valor){
//        return new Dinheiro(this.centavos - valor);
        this.centavos = this.centavos - valor;
        return this;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dinheiro dinheiro = (Dinheiro) o;
        return centavos == dinheiro.centavos;
    }

    @Override
    public int hashCode() {
        return Objects.hash(centavos);
    }

    public int centavos() {
        return this.centavos;
    }
}
