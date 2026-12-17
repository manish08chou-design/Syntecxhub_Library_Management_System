import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private String title;
    private String author;
    private String category;
    private int totalCopies;
    private int availableCopies;

    public Book(String id, String title, String author, String category, int copies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.totalCopies = copies;
        this.availableCopies = copies;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setCategory(String category) { this.category = category; }
    public void addCopies(int copies) {
        totalCopies += copies;
        availableCopies += copies;
    }

    public boolean borrowCopy() {
        if (availableCopies <= 0) return false;
        availableCopies--;
        return true;
    }

    public boolean returnCopy() {
        if (availableCopies >= totalCopies) return false;
        availableCopies++;
        return true;
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-28s | %-20s | %-14s | %d/%d available",
                id, title, author, category, availableCopies, totalCopies);
    }
}
