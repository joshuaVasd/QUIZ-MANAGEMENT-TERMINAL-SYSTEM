import java.util.ArrayList;

public class Subject {
    String name;
    User instructor;                         // null = not assigned to an instructor yet
    ArrayList<String> blocks = new ArrayList<>();   // e.g. "BSIT 2-D"

    // Creates a subject with a name and an optional assigned instructor
    Subject(String name, User instructor) {
        this.name = name;
        this.instructor = instructor;
    }

    // Returns a comma-separated list of assigned blocks, or "(none)" if unassigned
    public String formattedBlocks() {
        return blocks.isEmpty() ? "(none)" : String.join(", ", blocks);
    }
}
