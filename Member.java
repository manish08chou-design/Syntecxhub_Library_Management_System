import java.io.Serializable;

public class Member implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private final String name;
    private final String email;

    public Member(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return String.format("%-8s | %-24s | %s", id, name, email);
    }
}
