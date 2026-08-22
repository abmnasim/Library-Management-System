package src.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import src.model.Book;

public class BookRepository {
    private final List<Book> books;
    
    public BookRepository() {
        books = new ArrayList<>();
    }

    public BookRepository(List<Book> books) {
        this.books = books;
    }

    public void add(Book book) {
        books.add(book);
    }

    public void remove(Book book) {
        books.remove(book);
    }

    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    public Optional<Book> findById(int id) {
        return books.stream().filter(book -> book.getId() == id).findFirst();
    }

    public long count() {
        return books.size();
    }
}
