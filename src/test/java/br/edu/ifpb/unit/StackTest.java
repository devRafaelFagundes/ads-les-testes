package br.edu.ifpb.unit;
import br.edu.ifpb.EmptyStackException;
import br.edu.ifpb.Stack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StackTest {

    private Stack<Integer> stack;
    @BeforeEach
    public void init(){
         this.stack= new Stack<Integer>();
    }

    @Test
    public void testEmptyStack() {
        boolean empty = stack.isEmpty();
        assertTrue(empty);
    }
    @Test
    public void testNotEmptyStack() {
        stack.push(10);
        assertFalse(stack.isEmpty());
    }

    @Test
    public void testSizeStack() {
        stack.push(10);
        stack.push(20);
        stack.push(30);
        int size = stack.size();
        int expected = 3;
        assertEquals(expected,size);
    }
    @Test
    public void testPushPopStack() {
        stack.push(10);
        stack.push(20);
        stack.push(30);
        int result = stack.pop();
        result = stack.pop();
        int expected = 20;
        assertEquals(expected,result);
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

    @Test
    public void testRemoverSemValores() {
        assertThrows(EmptyStackException.class, () -> {
            Integer pop = stack.pop();
        });
    }

    @Test
    public void testRemoverComValores() {
        stack.push(1);
        Integer pop = stack.pop();
        int result = stack.size();
        int expected = 0;
        assertEquals(expected, result);
    }
}
