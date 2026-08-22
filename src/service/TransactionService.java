package src.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;

import src.exception.BookNotAvailableException;
import src.exception.BookNotFoundException;
import src.exception.BorrowLimitExceedException;
import src.exception.MemberNotFoundException;
import src.model.Book;
import src.model.BookStatus;
import src.model.Member;
import src.model.TeacherMember;
import src.model.Transaction;
import src.model.TransactionType;
import src.repository.TransactionRepository;
import src.util.IdGenerator;

public class TransactionService {
    private static final int STUDENT_BORROW_DAYS = 14;
    private static final int TEACHER_BORROW_DAYS = 30;
    private static final double LATE_FEE_PER_DAY = 10.0;

    private final BookService bookService;
    private final MemberService memberService;
    private final TransactionRepository transactionRepository;

    public TransactionService(BookService bookService, MemberService memberService, TransactionRepository transactionRepository) {
        this.bookService = bookService;
        this.memberService = memberService;
        this.transactionRepository = transactionRepository;
    }

    public void borrowBook(int bookId, int memberId) throws BookNotFoundException, BookNotAvailableException, MemberNotFoundException, BorrowLimitExceedException {
        Book book = bookService.findBook(bookId);
        Member member = memberService.findMember(memberId);

        if (book.getStatus() == BookStatus.BORROWED) {
            throw new BookNotAvailableException("Book is already borrowed.");
        }

        if (!member.canBorrow()) {
            throw new BorrowLimitExceedException("Member has reached the borrowing limit of " + member.getBorrowLimit());
        }

        book.setStatus(BookStatus.BORROWED);
        member.addBorrowedBook(bookId);

        Transaction transaction = new Transaction(IdGenerator.nextTransactionId(), bookId, memberId, TransactionType.BORROW);
        transactionRepository.add(transaction);

        System.out.println("Book borrowred successfully.");
        System.out.println("Borrow date: " + transaction.getBorrowDate());

        int days = member instanceof TeacherMember ? TEACHER_BORROW_DAYS : STUDENT_BORROW_DAYS;

        System.out.println("Due date: " + transaction.getBorrowDate().plusDays(days));
    }

    public double returnBook(int bookId, int memberId) throws BookNotFoundException, MemberNotFoundException {
        Book book = bookService.findBook(bookId);
        Member member = memberService.findMember(memberId);

        if (!member.hasBorrowedBook(bookId)) {
            throw new IllegalArgumentException("This member did not borrow this book.");
        }

        book.setStatus(BookStatus.AVAILABLE);

        member.removeBorrowedBook(bookId);

        LocalDate returnDate = LocalDate.now();
        Transaction borrowTransaction = findActiveBorrowTransaction(bookId, memberId);
        double lateFee = 0;
        if (borrowTransaction != null) {
            int allowedDays = member instanceof TeacherMember ? TEACHER_BORROW_DAYS : STUDENT_BORROW_DAYS;
            LocalDate dueDate = borrowTransaction.getBorrowDate().plusDays(allowedDays);
            long lateDays = ChronoUnit.DAYS.between(dueDate, returnDate);
            if (lateDays > 0) {
                lateFee = lateDays * LATE_FEE_PER_DAY;
            }
        }

        Transaction transaction = new Transaction(IdGenerator.nextTransactionId(), bookId, memberId, TransactionType.RETURN);
        transaction.setReturnDate(returnDate);
        transaction.setLateFee(lateFee);
        transactionRepository.add(transaction);

        System.out.println("Book returned successfully.");
        System.out.printf("Late fee: %.2f%n", lateFee);
        return lateFee;
    }

    private Transaction findActiveBorrowTransaction(int bookId, int memberId) {
        List<Transaction> transactions = transactionRepository.findAll();
        return transactions.stream().filter(t -> t.getBookId() == bookId && t.getMemberId() == memberId && t.getType() == TransactionType.BORROW && t.getReturnDate() == null).max(Comparator.comparing(Transaction::getBorrowDate)).orElse(null);
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll().stream().sorted(Comparator.comparing(Transaction::getId)).toList();
    }

    public List<Transaction> getMemberTransactions(int memberId) {
        return transactionRepository.findAll().stream().filter(t -> t.getMemberId() == memberId).toList();
    }
}
