package src.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import src.exception.BookNotAvailableException;
import src.exception.BookNotFoundException;
import src.exception.BorrowLimitExceedException;
import src.exception.MemberNotFoundException;
import src.model.Book;
import src.model.Member;
import src.model.Transaction;
import src.repository.BookRepository;
import src.repository.MemberRepository;
import src.repository.TransactionRepository;
import src.util.FileManager;
import src.util.IdGenerator;

public class Library {
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final TransactionRepository transactionRepository;

    private final BookService bookService;
    private final MemberService memberService;
    private final TransactionService transactionService;

    public Library() {
        bookRepository = new BookRepository();
        memberRepository = new MemberRepository();
        transactionRepository = new TransactionRepository();

        bookService = new BookService(bookRepository);
        memberService = new MemberService(memberRepository);
        transactionService = new TransactionService(bookService, memberService, transactionRepository);
    }

    public void addBook(String title, String author, String category) {
        Book book = new Book(IdGenerator.nextBookId(), title, author, category);
        bookService.addBook(book);
    }

    public void removeBook(int id) throws BookNotFoundException {
        bookService.removeBook(id);
    }

    public void addMember(String name, String email, String type) {
        Member member = memberService.createMember(IdGenerator.nextMemberId(), name, email, type);
        memberService.addMember(member);
    }

    public void borrowBook(int bookId, int memberId) throws BookNotFoundException, BookNotAvailableException, MemberNotFoundException, BorrowLimitExceedException {
        transactionService.borrowBook(bookId, memberId);
    }

    public double returnBook(int bookId, int memberId) throws BookNotFoundException, MemberNotFoundException {
        return transactionService.returnBook(bookId, memberId);
    }

    public Book findBook(int id) throws BookNotFoundException {
        return bookService.findBook(id);
    }

    public Member findMember(int id) throws MemberNotFoundException {
        return memberService.findMember(id);
    }

    public List<Book> getBooks() {
        return bookService.getAllBooks();
    }
    
    public List<Book> searchByTitle(String title) {
        return bookService.searchByTitle(title);
    }

    public List<Book> searchByAuthor(String author) {
        return bookService.searchByAuthor(author);
    }

    public List<Book> searchByCategory(String category) {
        return bookService.searchByCategory(category);
    }

    public List<Book> getAvailableBooks() {
        return bookService.getAvailableBooks();
    }

    public List<Book> getBorrowedBooks() {
        return bookService.getBorrBooks();
    }

    public List<Member> getMembers() {
        return memberService.getAllMembers();
    }

    public List<Transaction> getTransactions() {
        return transactionService.getAllTransactions();
    }

    public void saveData() {
        try {
            FileManager.saveBooks(bookRepository.findAll());
            FileManager.saveMembers(memberRepository.findAll());
            FileManager.saveTransaction(transactionRepository.findAll());
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error while saving data: " + e.getMessage());
        }
    }

    public void loadData() {
        try {
            List<Book> books = FileManager.loadBooks();
            Map<Integer, Member> members = FileManager.loadMembers();
            List<Transaction> transactions = FileManager.loadTransactions();
            bookRepository.findAll().forEach(bookRepository::remove);
            
            for (Book book : books) {
                bookRepository.add(book);
            }

            memberRepository.findAll().keySet().forEach(memberRepository::remove);
            for (Member member : members.values()) {
                memberRepository.add(member);
            }

            for (Transaction transaction: transactions) {
                transactionRepository.add(transaction);
            }

            updateIdGenerators(books, members, transactions);
            System.out.println("Data loaded successfully.");
        } catch (IOException e) {
            System.out.println("Error while loading data: " + e.getLocalizedMessage());
        }
    }

    private void updateIdGenerators(List<Book> books, Map<Integer, Member> members, List<Transaction> transactions) {
        int maxBookId = books.stream().mapToInt(Book::getId).max().orElse(0);
        int maxMemberId = members.keySet().stream().mapToInt(Integer::intValue).max().orElse(0);
        int maxTransactionId = transactions.stream().mapToInt(Transaction::getId).max().orElse(0);

        IdGenerator.setNextBookId(maxBookId + 1);
        IdGenerator.setNextMemberId(maxMemberId + 1);
        IdGenerator.setNextTransactionId(maxTransactionId + 1);
    }
}
