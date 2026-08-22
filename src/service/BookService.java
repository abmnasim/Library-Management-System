package src.service;

import java.util.Comparator;
import java.util.List;

import src.exception.BookNotFoundException;
import src.model.Book;
import src.model.BookStatus;
import src.repository.BookRepository;

public class BookService {
    private final BookRepository bookRepository;
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void addBook(Book book) {
        bookRepository.add(book);
        System.out.println("Book added successfully.");
    }

    public void removeBook(int id) throws BookNotFoundException {
        Book book = bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book with ID " + id + " not found."));
        bookRepository.remove(book);
        System.out.println("Book removed successfully.");
    }

    public Book findBook(int id) throws BookNotFoundException {
        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book with ID " + id + " not found."));
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> searchByTitle(String keyword) {
        return bookRepository.findAll().stream().filter(book -> book.getTitle().toLowerCase().contains(keyword.toLowerCase())).sorted(Comparator.comparing(Book::getTitle)).toList();
    }

    public List<Book> searchByAuthor(String keyword) {
        return bookRepository.findAll().stream().filter(book -> book.getAuthor().toLowerCase().contains(keyword.toLowerCase())).sorted(Comparator.comparing(Book::getAuthor)).toList();
    }

    public List<Book> searchByCategory(String category) {
        return bookRepository.findAll().stream().filter(book -> book.getCategory().equalsIgnoreCase(category)).sorted(Comparator.comparing(Book::getTitle)).toList();
    }

    public List<Book> getAvailableBooks() {
        return bookRepository.findAll().stream().filter(book -> book.getStatus() == BookStatus.AVAILABLE).sorted(Comparator.comparing(Book::getTitle)).toList();
    }

    public List<Book> getBorrBooks() {
        return bookRepository.findAll().stream().filter(book -> book.getStatus() == BookStatus.BORROWED).sorted(Comparator.comparing(Book::getTitle)).toList();
    }
}
