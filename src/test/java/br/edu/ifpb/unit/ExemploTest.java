package br.edu.ifpb.unit;

import br.edu.ifpb.EmptyStackException;
import br.edu.ifpb.Stack;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ExemploTest {
        int i = 10;
        @Test
        public void teste1() {
            i++;
//            System.out.println(i);
            assertEquals(11, i);
        }
        @Test
        public void teste2() {
            i++;
//            System.out.println(i);
            assertNotEquals(12, i); //independentes
            assertEquals(11, i);
        }
    }
