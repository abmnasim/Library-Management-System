package src.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import src.model.Book;
import src.model.BookStatus;
import src.model.Member;
import src.model.StudentMember;
import src.model.TeacherMember;
import src.model.Transaction;
import src.model.TransactionType;

public class FileManager {
    private static final String DATA_DIRECTORY = "data";
    private static final String BOOK_FILE = DATA_DIRECTORY + File.separator + "books.txt";
    private static final String MEMBER_FILE = DATA_DIRECTORY + File.separator + "members.txt";
    private static final String TRANSACTION_FILE = DATA_DIRECTORY + File.separator + "transactions.txt";

    private FileManager() {}

    public static void initializeDataDirectory() {
        try {
            Files.createDirectories(Paths.get(DATA_DIRECTORY));
        } catch (IOException e) {
            System.out.println("Could not create data directory: " + e.getLocalizedMessage());
        }
    }

    public static void saveBooks(Collection<Book> books) throws IOException {
        initializeDataDirectory();

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(BOOK_FILE))) {
            for (Book book : books) {
                writer.write(book.toFileString());
                writer.newLine();
            }
        }
    }

    public static List<Book> loadBooks() throws IOException {
        initializeDataDirectory();

        List<Book> books = new ArrayList<>();
        Path path = Paths.get(BOOK_FILE);
        if (!Files.exists(path)) {
            return books;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\|", -1);

                if (parts.length < 5) {
                    continue;
                }

                try {
                    int id = Integer.parseInt(parts[0]);
                    BookStatus status = BookStatus.valueOf(parts[4]);
                    Book book = new Book(id, parts[1], parts[2], parts[3], status);

                    books.add(book);
                } catch (Exception e) {
                    System.out.println("Invalid book data: " + line);
                }
            }
        }
        return books;
    }

    public static void saveMembers(Map<Integer, Member> members) throws IOException {
        initializeDataDirectory();

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(MEMBER_FILE))) {
            for (Member member : members.values()) {
                writer.write(member.toFileString());
                writer.newLine();
            }
        }
    }

    public static Map<Integer, Member> loadMembers() throws IOException {
        initializeDataDirectory();

        Map<Integer, Member> members = new HashMap<>();

        Path path = Paths.get(MEMBER_FILE);
        if (!Files.exists(path)) {
            return members;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\|", -1);

                if (parts.length < 5) {
                    continue;
                }

                try {
                    int id = Integer.parseInt(parts[0]);
                    String type =parts[1];
                    String name = parts[2];
                    String email = parts[3];

                    List<Integer> borrowedBooks = new ArrayList<>();
                    if (!parts[4].isEmpty()) {
                        String[] ids = parts[4].split(",");
                        for (String bookId : ids) {
                            borrowedBooks.add(Integer.parseInt(bookId.trim()));
                        }
                    }

                    Member member;
                    if ("STUDENT".equals(type)) {
                        member = new StudentMember(id, name, email, borrowedBooks);
                    } else if ("TEACHER".equals(type)) {
                        member = new TeacherMember(id, name, email, borrowedBooks);
                    } else {
                        continue;
                    }
                    members.put(id, member);
                } catch (Exception e) {
                    System.out.println("Invalid member data: " + line);
                }
            }
        }
        return members;
    }

    public static void saveTransaction(Collection<Transaction> transactions) throws IOException {
        initializeDataDirectory();

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(TRANSACTION_FILE))) {
            for (Transaction transaction : transactions) {
                writer.write(transaction.toFileString());
                writer.newLine();
            }
        }
    }

    public static List<Transaction> loadTransactions() throws IOException {
        initializeDataDirectory();

        List<Transaction> transactions = new ArrayList<>();

        Path path = Paths.get(TRANSACTION_FILE);

        if (!Files.exists(path)) {
            return transactions;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\|", -1);
                if (parts.length < 7) {
                    continue;
                }

                try {
                    int id = Integer.parseInt(parts[0]);
                    int bookId = Integer.parseInt(parts[1]);
                    int memberId = Integer.parseInt(parts[2]);
                    LocalDate borrowDate = parts[3].isEmpty() ? null : LocalDate.parse(parts[3]);
                    LocalDate returnDate = parts[4].isEmpty() ? null : LocalDate.parse(parts[4]);
                    TransactionType type = TransactionType.valueOf(parts[5]);
                    double lateFee = Double.parseDouble(parts[6]);
                    Transaction transaction = new Transaction(id, bookId, memberId, borrowDate, returnDate, type, lateFee);
                    transactions.add(transaction);
                } catch (Exception e) {
                    System.out.println("Invalid transaction data: " + line);
                }
            }
        }
        return transactions;
    }
}
