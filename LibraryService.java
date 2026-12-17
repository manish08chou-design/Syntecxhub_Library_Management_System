import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class LibraryService {
    private final Map<String, Book> books = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final List<Loan> loans = new ArrayList<>();
    private final String dataFile = "data/library.dat";

    public LibraryService() {
        load();
        if (books.isEmpty() && members.isEmpty()) addSampleData();
    }

    public Collection<Book> getBooks() { return books.values(); }
    public Collection<Member> getMembers() { return members.values(); }
    public List<Loan> getLoans() { return loans; }

    public boolean addBook(Book book) {
        if (books.containsKey(book.getId())) return false;
        books.put(book.getId(), book);
        save();
        return true;
    }

    public boolean addMember(Member member) {
        if (members.containsKey(member.getId())) return false;
        members.put(member.getId(), member);
        save();
        return true;
    }

    public Book findBook(String id) { return books.get(id.toUpperCase()); }
    public Member findMember(String id) { return members.get(id.toUpperCase()); }

    public List<Book> searchBooks(String query) {
        String q = query.toLowerCase();
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getId().toLowerCase().contains(q) || b.getTitle().toLowerCase().contains(q)
                    || b.getAuthor().toLowerCase().contains(q) || b.getCategory().toLowerCase().contains(q))
                result.add(b);
        }
        return result;
    }

    public String borrowBook(String bookId, String memberId) {
        Book book = findBook(bookId);
        Member member = findMember(memberId);
        if (book == null) return "Book ID not found.";
        if (member == null) return "Member ID not found.";
        if (!book.borrowCopy()) return "No copies currently available.";
        LocalDate today = LocalDate.now();
        loans.add(new Loan(book.getId(), member.getId(), today, today.plusDays(14)));
        save();
        return "Book issued successfully. Due date: " + today.plusDays(14);
    }

    public String returnBook(String bookId, String memberId) {
        Book book = findBook(bookId);
        if (book == null) return "Book ID not found.";
        for (int i = loans.size() - 1; i >= 0; i--) {
            Loan loan = loans.get(i);
            if (loan.isActive() && loan.getBookId().equalsIgnoreCase(bookId)
                    && loan.getMemberId().equalsIgnoreCase(memberId)) {
                loan.markReturned();
                book.returnCopy();
                save();
                return "Book returned successfully.";
            }
        }
        return "No active loan found for that book/member combination.";
    }

    public List<Loan> activeLoans() {
        List<Loan> active = new ArrayList<>();
        for (Loan loan : loans) if (loan.isActive()) active.add(loan);
        return active;
    }

    public void save() {
        try {
            File folder = new File("data");
            if (!folder.exists()) folder.mkdirs();
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(dataFile))) {
                out.writeObject(new ArrayList<>(books.values()));
                out.writeObject(new ArrayList<>(members.values()));
                out.writeObject(loans);
            }
        } catch (IOException e) {
            System.out.println("Warning: data could not be saved: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void load() {
        File file = new File(dataFile);
        if (!file.exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            for (Book b : (List<Book>) in.readObject()) books.put(b.getId(), b);
            for (Member m : (List<Member>) in.readObject()) members.put(m.getId(), m);
            loans.addAll((List<Loan>) in.readObject());
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Existing data could not be loaded. Starting with fresh data.");
        }
    }

    private void addSampleData() {
        books.put("B101", new Book("B101", "Clean Code", "Robert C. Martin", "Programming", 3));
        books.put("B102", new Book("B102", "Effective Java", "Joshua Bloch", "Programming", 2));
        books.put("B103", new Book("B103", "Atomic Habits", "James Clear", "Self Help", 2));
        members.put("M101", new Member("M101", "Demo Student", "demo@example.com"));
        save();
    }
}
