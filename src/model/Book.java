package src.model;

public class Book {
    private int id;
    private String title;
    private String author;
    private String category;
    private BookStatus status;

    public Book(int id, String title, String author, String category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.status = BookStatus.AVAILABLE;
    }

    public Book(int id, String title, String author, String category, BookStatus status) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public BookStatus getStaatus() {
        return status;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }

    public String toFileString() {
        return id + "|" + title + "|" + author + "|" + category + "|" + status;
    }

    @Override
    public String toString() {
        return String.format("%-5d %-30s %-25s %-15s %-10s", id, title, author, category, status);
    }
}
