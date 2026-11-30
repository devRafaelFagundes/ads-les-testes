package br.edu.ifpb;

public class Math {
    public int fatorial(int n) {
        if(n<0){
            return 0;
        }
        int fat = 1;
        for (int i = 1; i <= n; i++)
            fat = fat * i;
        return fat;
    }
}
