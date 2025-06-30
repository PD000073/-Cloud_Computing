package de.tum.in.ase.eist;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BookTest {

	// TODO 1: Test getTitle()
    @Test
    void testGetTitle() {
        String title = "Effective Java";
        String author = "Joshua Bloch";
        String[] pages = {"Page 1", "Page 2", "Page 3"};
        Book book = new Book(title, author, pages);

        assertEquals(title, book.getTitle());
    }

	// TODO 2: Test getAuthor()
    @Test
    void testGetAuthor() {
        String title = "Effective Java";
        String author = "Joshua Bloch";
        String[] pages = {"Page 1", "Page 2", "Page 3"};
        Book book = new Book(title, author, pages);

        assertEquals(author, book.getAuthor());
    }

    // TODO 3: Test getPageCount() when zero pages
    @Test
    void testNoPages() {
        String title = "Empty Book";
        String author = "No Author";
        String[] pages = {};
        Book book = new Book(title, author, pages);

        assertEquals(0, book.getPageCount());
    }
    // TODO 4: Test getPageCount() when three pages
    @Test
    void testThreePages() {
        String title = "Effective Java";
        String author = "Joshua Bloch";
        String[] pages = {"Page 1", "Page 2", "Page 3"};
        Book book = new Book(title, author, pages);

        assertEquals(3, book.getPageCount());
    }

}
