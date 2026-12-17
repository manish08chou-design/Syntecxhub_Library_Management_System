import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final LibraryService library = new LibraryService();

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("     LIBRARY MANAGEMENT SYSTEM");
        System.out.println("====================================");
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1: listBooks(); break;
                case 2: addBook(); break;
                case 3: searchBooks(); break;
                case 4: addMember(); break;
                case 5: listMembers(); break;
                case 6: borrowBook(); break;
                case 7: returnBook(); break;
                case 8: listLoans(); break;
                case 9: showStats(); break;
                case 0: library.save(); running = false; System.out.println("Goodbye!"); break;
                default: System.out.println("Invalid choice. Please select from the menu.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\\n1. View all books  2. Add book  3. Search books");
        System.out.println("4. Register member  5. View members");
        System.out.println("6. Issue/borrow book  7. Return book");
        System.out.println("8. View active loans  9. Library summary  0. Exit");
    }

    private static void listBooks() {
        System.out.println("\\nBOOK INVENTORY");
        System.out.println("ID       | TITLE                        | AUTHOR               | CATEGORY       | COPIES");
        for (Book b : library.getBooks()) System.out.println(b);
        if (library.getBooks().isEmpty()) System.out.println("No books found.");
    }

    private static void addBook() {
        String id = readText("Book ID (e.g. B104): ").toUpperCase();
        String title = readText("Title: ");
        String author = readText("Author: ");
        String category = readText("Category: ");
        int copies = readPositiveInt("Number of copies: ");
        if (library.addBook(new Book(id, title, author, category, copies)))
            System.out.println("Book added successfully.");
        else System.out.println("That Book ID already exists.");
    }

    private static void searchBooks() {
        String q = readText("Search by ID, title, author, or category: ");
        List<Book> results = library.searchBooks(q);
        for (Book b : results) System.out.println(b);
        if (results.isEmpty()) System.out.println("No matching books found.");
    }

    private static void addMember() {
        String id = readText("Member ID (e.g. M102): ").toUpperCase();
        String name = readText("Full name: ");
        String email = readText("Email: ");
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            System.out.println("Please enter a valid email address.");
            return;
        }
        if (library.addMember(new Member(id, name, email)))
            System.out.println("Member registered successfully.");
        else System.out.println("That Member ID already exists.");
    }

    private static void listMembers() {
        System.out.println("\\nMEMBERS");
        for (Member m : library.getMembers()) System.out.println(m);
        if (library.getMembers().isEmpty()) System.out.println("No members registered.");
    }

    private static void borrowBook() {
        String bookId = readText("Book ID: ").toUpperCase();
        String memberId = readText("Member ID: ").toUpperCase();
        System.out.println(library.borrowBook(bookId, memberId));
    }

    private static void returnBook() {
        String bookId = readText("Book ID: ").toUpperCase();
        String memberId = readText("Member ID: ").toUpperCase();
        System.out.println(library.returnBook(bookId, memberId));
    }

    private static void listLoans() {
        System.out.println("\\nACTIVE LOANS");
        List<Loan> active = library.activeLoans();
        for (Loan loan : active) System.out.println(loan);
        if (active.isEmpty()) System.out.println("No active loans.");
    }

    private static void showStats() {
        int totalCopies = 0, available = 0;
        for (Book b : library.getBooks()) {
            totalCopies += b.getTotalCopies();
            available += b.getAvailableCopies();
        }
        System.out.println("\\nLIBRARY SUMMARY");
        System.out.println("Unique book titles : " + library.getBooks().size());
        System.out.println("Registered members: " + library.getMembers().size());
        System.out.println("Total copies      : " + totalCopies);
        System.out.println("Available copies  : " + available);
        System.out.println("Books on loan     : " + library.activeLoans().size());
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("Input cannot be blank.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a whole number."); }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) return value;
            System.out.println("Value must be greater than zero.");
        }
    }
}
