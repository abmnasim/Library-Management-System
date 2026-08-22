package src.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private int id;
    private int bookId;
    private int memberId;
    
    private LocalDate borrowDate;
    private LocalDate returnDate;

    private TransactionType type;
    private double lateFee;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    public Transaction(int id, int bookId, int memberId, TransactionType type) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.type = type;

        if (type == TransactionType.BORROW) {
            this.borrowDate = LocalDate.now();
        } else {
            this.returnDate = LocalDate.now();
        }
    }

    public Transaction(int id, int bookId, int memberId, LocalDate borrowDate, LocalDate returnDate, TransactionType type, double lateFee) {
        this.id = id;
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
        this.type = type;
        this.lateFee = lateFee;
    }

    public int getId() {
        return id;
    }

    public int getBookId() {
        return bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public TransactionType getType() {
        return type;
    }

    public double getLateFee() {
        return lateFee;
    }

    public void setReturnDate(LocalDate returDate) {
        this.returnDate = returDate;
    }

    public void setLateFee(double lateFee) {
        this.lateFee = lateFee;
    }

    public String toFileString() {
        String borrow = borrowDate == null ? "" : borrowDate.format(FORMATTER);
        String returned = returnDate == null ? "" : returnDate.format(FORMATTER);

        return id + "|" + bookId + "|" + memberId + "|" + borrow + "|" + returned + "|" + type + "|" + lateFee;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-8d %-10d %-12s", id, bookId, memberId, borrowDate == null ? "-" : borrowDate, returnDate == null ? "-" : returnDate, type, lateFee);
    }
}
