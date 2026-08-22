package src.util;

public class IdGenerator {
    private static int bookId = 1;
    private static int memberId = 1;
    private static int transactionId = 1;

    private IdGenerator() {}

    public static int nextBookId() {
        return bookId++;
    }

    public static int nextMemberId() {
        return memberId++;
    }

    public static int nextTransactionId() {
        return transactionId++;
    }

    public static void setNextBookId(int id) {
        bookId = id;
    }

    public static void setNextMemberId(int id) {
        memberId = id;
    }

    public static void setNextTransactionId(int id) {
        transactionId = id;
    }
}
