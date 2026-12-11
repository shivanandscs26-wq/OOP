class Book {
    private final int bookId;
    private final String title, author;
    private final double price;
    private static int count;

    Book(int bookId, String title, String author, double price) {
        if (price < 0) throw new IllegalArgumentException("Negative price.");
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        count++;
    }

    boolean search(int id) { return bookId == id; }
    boolean search(String text) { return title.equalsIgnoreCase(text); }
    Book costlier(Book other) { return price >= other.price ? this : other; }
    static int getCount() { return count; }

    void display() {
        System.out.printf("%d | %s | %s | Rs. %.2f%n",
                bookId, title, author, price);
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Book first = new Book(101, "Java Basics", "A. Rao", 450);
        Book second = new Book(102, "OOP with Java", "R. Kumar", 650);
        Book third = new Book(103, "Java Practice", "M. Shah", 500);
        Book[] books = {first, second, third};
        System.out.println("--- All Books ---");
        for (Book book : books) book.display();
        System.out.println("--- Search by ID: 102 ---");
        for (Book book : books) if (book.search(102)) book.display();
        System.out.println("--- Search by title: java basics ---");
        for (Book book : books)
            if (book.search("java basics")) book.display();
        System.out.println("ID 999 matches first book: " + first.search(999));
        System.out.println("--- Costlier of first and second ---");
        first.costlier(second).display();
        System.out.println("Total books created: " + Book.getCount());
    }
}
