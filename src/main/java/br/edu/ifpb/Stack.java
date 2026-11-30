package br.edu.ifpb;

import java.util.ArrayList;
import java.util.List;

public class Stack<T> {
    private List<T> elements = new java.util.LinkedList<T>();
    private int size = 0;
    public int size() {
        return size;
    }
    public int sizes() {
        if(size>10){
        }
        if(elements==null){
        }else{
        }
        return size;
    }
    public boolean isEmpty() {
        return (size == 0);
    }
    public void push(T elem) {
        elements.add(elem);
        size++;
    }
    public T pop() throws EmptyStackException {
        if (isEmpty())
            throw new EmptyStackException();
        T elem = elements.remove(size-1);
        size--;
        return elem;
    }
}