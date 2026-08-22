package src;

import java.util.List;
import java.util.Scanner;

import src.exception.BookNotAvailableException;
import src.exception.BookNotFoundException;
import src.exception.BorrowLimitExceedException;
import src.exception.MemberNotFoundException;
import src.model.Book;
import src.model.Member;
import src.model.Transaction;
import src.service.Library;
import src.util.FileManager;
import src.util.InputValidator;

/**
 * Main
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {
        FileManager.initializeDataDirectory();
        library.loadData();
        runApplication();
        library.saveData();
        scanner.close();
        System.out.println("\nThank you for using the Library Management System.");
    }

    private static void runApplication() {
        while (true) {
            showMenu();
            int choice = InputValidator.readInt(scanner, "Enter choice: ");
            System.out.println();

            try {
                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        removeBook();
                        break;
                    case 3:
                        listBooks();
                        break;
                    case 4:
                        searchBooks();
                        break;
                    case 5:
                        addMember();
                        break;
                    case 6:
                        listMembers();
                        break;
                    case 7:
                        borrowBook();
                        break;
                    case 8:
                        returnBook();
                        break;
                    case 9:
                        showTransactions();
                        break;
                    case 10:
                        library.saveData();
                        break;
                    case 11:
                        library.loadData();
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Invalid option.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e.getLocalizedMessage());
            }
            System.out.println();
        }
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("=================================================================");
        System.out.println("                LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=================================================================");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. List Books");
        System.out.println("4. Search Book");
        System.out.println("5. Add Member");
        System.out.println("6. List Members");
        System.out.println("7. Borrow Book");
        System.out.println("8. Return Book");
        System.out.println("9. Trabsaction History");
        System.out.println("10. Save Data");
        System.out.println("11. Load Data");
        System.out.println("0. Exit");
        System.out.println("=================================================================");
    }

    private static void addBook() {
        System.out.println("---------- ADD BOOK ----------");
        String title = InputValidator.readString(scanner, "Title: ");
        String author = InputValidator.readString(scanner, "Author: ");
        String category = InputValidator.readString(scanner, "Category: ");

        library.addBook(title, author, category);
    }

    private static void removeBook() throws BookNotFoundException {
        System.out.println("---------- REMOVE BOOK ----------");
        int id = InputValidator.readInt(scanner, "Book ID: ");
        library.removeBook(id);
    }

    private static void listBooks() {
        System.out.println("---------- BOOK LIST ----------");
        List<Book> books = library.getBooks();
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        printBookHeader();
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static void searchBooks() {
        System.out.println("---------- SEARCH BOOK ----------");
        System.out.println("1. Search by title");
        System.out.println("2. Search by author");
        System.out.println("3. Search by category");
        System.out.println("4. Available books");
        System.out.println("5. Borrowed books");

        int choice = InputValidator.readInt(scanner, "Choice: ");

        List<Book> results;
        switch (choice) {
            case 1:
                String title = InputValidator.readString(scanner, "Title keyword: ");
                results = library.searchByTitle(title);
                break;
             case 2:
                String author = InputValidator.readString(scanner, "Author keyword: ");
                results = library.searchByAuthor(author);
                break;
             case 3:
                String category = InputValidator.readString(scanner, "Category keyword: ");
                results = library.searchByCategory(category);
                break;
             case 4:
                results = library.getAvailableBooks();
                break;
             case 5:
                results = library.getBorrowedBooks();
                break;
            default:
                System.out.println("Invalid search option");
                return;
        }

        System.out.println();

        if (results.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        printBookHeader();
        for (Book book : results) {
            System.out.println(book);
        }
    }

    private static void addMember() {
        System.out.println("---------- Add MEMBER ----------");
        String name = InputValidator.readString(scanner, "Name: ");
        String email = InputValidator.readEmail(scanner, "Email: ");
        System.out.println("1. Student");
        System.out.println("2. Teacher");

        int type = InputValidator.readInt(scanner, "Member type: ");
        String memberType;

        if (type == 1) {
            memberType = "student";
        } else if (type == 2) {
            memberType = "teacher";
        } else {
            System.out.println("Invalid member type.");
            return;
        }

        library.addMember(name, email, memberType);
    }

    private static void listMembers() {
        System.out.println("---------- MEMBER LIST ----------");
        List<Member> members = library.getMembers();
        if (members.isEmpty()) {
            System.out.println("No members available.");
            return;
        }

        printMemberHeader();
        for (Member member : members) {
            System.out.println(member);
        }
    }

    private static void borrowBook() throws BookNotFoundException, BookNotAvailableException, MemberNotFoundException, BorrowLimitExceedException {
        System.out.println("---------- BORROW BOOK ----------");
        int bookId = InputValidator.readInt(scanner, "Book ID: ");
        int memberId = InputValidator.readInt(scanner, "Member ID: ");
        library.borrowBook(bookId, memberId);
    }

    private static void returnBook() throws BookNotFoundException, MemberNotFoundException {
        System.out.println("---------- RETURN BOOK ----------");
        int bookId = InputValidator.readInt(scanner, "Book ID: ");
        int memberId = InputValidator.readInt(scanner, "Member ID: ");
        library.returnBook(bookId, memberId);
    }

    private static void showTransactions() {
        System.out.println("---------- TRANSACTION HISTORY ----------");
        List<Transaction> transactions = library.getTransactions();
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        printTransactionHeader();
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    private static void printBookHeader() {
        System.out.printf("%-5s %-30s %-25s %-15s %-10s%n", "ID", "TITLE", "AUTHOR", "CATEGORYU", "STATUS");
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
    }

    private static void printMemberHeader() {
        System.out.printf("%-5s %-20s %-25s %-12s %-20s%n", "ID", "NAME", "EMAIL", "TYPE", "BORROWED/LIMIT");
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
    }

    private static void printTransactionHeader() {
        System.out.printf("%-5s %-8s %-10s %-12s %-12s %-10s %s%n", "ID", "BOOK", "MEMBER", "BORROW DATE", "RETURN DATE", "TYPE", "LATE FEE");
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
}