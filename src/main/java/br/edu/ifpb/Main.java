package br.edu.ifpb;

public class Main {
    public static void main(String[] args) {
        Math math = new Math();
        int seg = math.fatorial(2);

        assert 6 == seg;
        System.out.println(seg);
    }
}
