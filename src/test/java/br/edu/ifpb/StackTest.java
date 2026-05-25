package br.edu.ifpb;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class StackTest {

    private Stack<Integer> stack;
    @Before
    public void init(){
         this.stack= new Stack<Integer>();
    }

    @Test
    public void testEmptyStack() {
        boolean empty = stack.isEmpty();
        assertTrue(empty);
    }
    @Test
    public void testEmptyStackdepoisDeInserir() {
        stack.push(10);
        stack.pop();
        boolean empty = stack.isEmpty();
        assertTrue(empty);
    }
    @Test
    public void testInserirValoresPositivos() {
        stack.push(10);
        stack.push(15);
        stack.push(25);
        int result = stack.size();
        int expected = 3;
        assertEquals(expected, result);
    }
    @Test
    public void testInserirValoresNegativos() {
        stack.push(-10);
        stack.push(-15);
        stack.push(-25);
        int result = stack.size();
        int expected = 3;
        assertEquals(expected, result);
    }
    @Test
    public void testInserirValoresNulos() {
        stack.push(null);
        stack.push(null);
        stack.push(null);
        int result = stack.size();
        int expected = 3;
        assertEquals(expected, result);
    }

    @Test(expected = EmptyStackException.class)
    public void testRemoverSemValores() {
        Integer pop = stack.pop();
        int result = stack.size();
        int expected = 0;
        assertEquals(expected, result);
    }

    @Test//(expected = EmptyStackException.class)
    public void testRemoverComValores() {
        stack.push(1);
        Integer pop = stack.pop();
        int result = stack.size();
        int expected = 0;
        assertEquals(expected, result);
    }

}
