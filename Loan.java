import java.io.Serializable;
import java.time.LocalDate;

public class Loan implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String bookId;
    private final String memberId;
    private final LocalDate borrowedOn;
    private final LocalDate dueOn;
    private LocalDate returnedOn;

    public Loan(String bookId, String memberId, LocalDate borrowedOn, LocalDate dueOn) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowedOn = borrowedOn;
        this.dueOn = dueOn;
    }

    public String getBookId() { return bookId; }
    public String getMemberId() { return memberId; }
    public LocalDate getBorrowedOn() { return borrowedOn; }
    public LocalDate getDueOn() { return dueOn; }
    public LocalDate getReturnedOn() { return returnedOn; }
    public boolean isActive() { return returnedOn == null; }
    public void markReturned() { returnedOn = LocalDate.now(); }

    @Override
    public String toString() {
        return bookId + " | Member: " + memberId + " | Borrowed: " + borrowedOn
                + " | Due: " + dueOn + " | Status: " + (isActive() ? "BORROWED" : "RETURNED");
    }
}
