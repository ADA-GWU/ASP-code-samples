import java.util.ArrayList;
import java.util.List;

class Book {
    public static List<Book> BOOKS = new ArrayList<>();

    public String title;
    public int available;

    Book(String title, int copies) {
        this.title = title;
        this.available = copies;
        BOOKS.add(this);
    }
}

class Member {
    public String name;
    public String email;
    public double balance = 0.0;

    Member(String name, String email) {
        this.name = name;
        this.email = email;
    }
}

class Library {
    public static double FINE_PER_DAY = 0.50;

    boolean borrow(Member member, String title) {
        for (Book book : Book.BOOKS) {
            if (book.title.equals(title) && book.available > 0) {
                book.available--;
                System.out.println("Email to " + member.email + ": you borrowed '" + title + "'");
                return true;
            }
        }
        System.out.println("Not available");
        return false;
    }

    void returnBook(Member member, String title, int daysLate, boolean sendEmail) {
        for (Book book : Book.BOOKS) {
            if (book.title.equals(title)) {
                book.available++;
                member.balance += daysLate * FINE_PER_DAY;
                if (sendEmail) {
                    System.out.println("Email to " + member.email + ": thanks for returning '" + title + "'");
                }
            }
        }
    }

    void printReport(boolean asHtml) {
        if (asHtml) {
            System.out.println("<ul>");
            for (Book book : Book.BOOKS) {
                System.out.println("<li>" + book.title + ": " + book.available + "</li>");
            }
            System.out.println("</ul>");
        } else {
            for (Book book : Book.BOOKS) {
                System.out.println(book.title + ": " + book.available);
            }
        }
    }

    double celsiusToFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        new Book("Clean Code", 1);
        new Book("Effective Java", 2);
        Member aysel = new Member("Aysel", "aysel@example.com");

        Library lib = new Library();
        lib.borrow(aysel, "Clean Code");
        lib.returnBook(aysel, "Clean Code", 4, true);
        lib.printReport(false);
        System.out.println("Balance: " + aysel.balance);
    }
}
