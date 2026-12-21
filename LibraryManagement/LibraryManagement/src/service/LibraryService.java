package service;

import java.util.ArrayList;
import model.Book;

public class LibraryService {
    private ArrayList<Book> books = new ArrayList<>();

    public boolean addBook(Book book) {
        if (searchBook(book.getBookId()) != null) {
            return false;
        }
        books.add(book);
        return true;
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }

    public Book searchBook(String id) {
        for (Book b : books) {
            if (b.getBookId().equalsIgnoreCase(id)) {
                return b;
            }
        }
        return null;
    }

    public boolean updateBook(String id, String title, String author,
                              String category, double price) {
        Book b = searchBook(id);
        if (b != null) {
            b.setTitle(title);
            b.setAuthor(author);
            b.setCategory(category);
            b.setPrice(price);
            return true;
        }
        return false;
    }

    public boolean deleteBook(String id) {
        Book b = searchBook(id);
        if (b != null) {
            books.remove(b);
            return true;
        }
        return false;
    }

    // Returns true if the book is now issued, false if now available.
    // Returns null if the book does not exist.
    public Boolean toggleIssue(String id) {
        Book b = searchBook(id);
        if (b == null) {
            return null;
        }
        b.setIssued(!b.isIssued());
        return b.isIssued();
    }
}
