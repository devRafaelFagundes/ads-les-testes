package br.edu.ifpb.unit;

import br.edu.ifpb.book.BookConst;
import br.edu.ifpb.book.BookSearch;
import br.edu.ifpb.book.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BookUnitTest {
    private BookService service;
    @BeforeEach
    public void init() {
        service = new MockBookService();
    }
    @Test
    public void testGetBook() {
        BookSearch bs = new BookSearch(service);
        String titulo = bs.getBook(1234).getTitulo();
        assertEquals("Eng Soft Moderna", titulo);
    }

    @Test
    public void testGetBookNull() {
        BookSearch bs = new BookSearch(service);
        String titulo = bs.getBook(-1).getTitulo();
        assertEquals("NULL", titulo);
    }
    class MockBookService implements BookService{

        @Override
        public String search(int isbn) {
            if (isbn == 1234) {
                return BookConst.ESM;
            }
            return BookConst.NULLBOOK;
        }
    }
}
