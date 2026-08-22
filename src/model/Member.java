package src.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Member {
    protected int id;
    protected String name;
    protected String email;

    private List<Integer> borrowedBookIds;

    public Member(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.borrowedBookIds = new ArrayList<>();
    }

    public Member(int id, String name, String email, List<Integer> borrowedBookIds) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.borrowedBookIds = new ArrayList<>(borrowedBookIds);
    }

    public abstract int getBorrowLimit();
    public abstract String getMemberType();
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }

    public List<Integer> getBorrowedBookIds() {
        return borrowedBookIds;
    }

    public boolean canBorrow() {
        return borrowedBookIds.size() < getBorrowLimit();
    }

    public void addBorrowedBook(int bookId) {
        borrowedBookIds.add(bookId);
    }

    public void removeBorrowedBook(int bookId) {
        borrowedBookIds.remove(Integer.valueOf(bookId));
    }

    public boolean hasBorrowedBook(int bookId) {
        return borrowedBookIds.contains(bookId);
    }

    public String toFileString() {
        String borrowedBooks = borrowedBookIds.stream().map(String::valueOf).reduce("", (a, b) -> a.isEmpty() ? b : a + "," + b);
        return id + "|" + getMemberType() + "|" + name + "|" + email + "|" + borrowedBooks;
    }

    @Override
    public String toString() {
        return String.format("%-5d $-20s %-25s %-12s %-10d/%-10d", id, name, email, getMemberType(), borrowedBookIds.size(), getBorrowLimit());
    }
}
