import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Quiz {
    static final String PENDING = "PENDING";
    static final String APPROVED = "APPROVED";
    static final String REJECTED = "REJECTED";

    static final String MULTIPLE_CHOICE = "MULTIPLE CHOICE";
    static final String TRUE_OR_FALSE = "TRUE OR FALSE";

    static final DateTimeFormatter DEADLINE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    String subject;
    String name;
    User instructor;
    String type;
    ArrayList<Question> questions = new ArrayList<>();
    String status = PENDING;
    int takers = 0;   // number of students who finished this quiz
    int timeLimit;    // time limit in minutes
    LocalDateTime deadline;

    // Creates a new quiz in PENDING status with its metadata and deadline
    Quiz(String subject, String name, User instructor, int timeLimit, String type, LocalDateTime deadline) {
        this.subject = subject;
        this.name = name;
        this.instructor = instructor;
        this.timeLimit = timeLimit;
        this.type = type;
        this.deadline = deadline;
    }

    // Returns true if the current date and time is past the quiz deadline
    public boolean isPastDeadline() {
        return LocalDateTime.now().isAfter(deadline);
    }

    // Returns the quiz deadline formatted as yyyy-MM-dd HH:mm
    public String formattedDeadline() {
        return deadline.format(DEADLINE_FORMAT);
    }

    // Appends a question to this quiz
    public void addQuestion(Question q) {
        questions.add(q);
    }

    // Prints the quiz summary along with its approval status and closed indicator
    public void quizInfo() {
        quizInfo((isPastDeadline() ? " (CLOSED)" : "") + " | Status: " + status);
    }

    // Prints the quiz summary followed by custom trailing status text
    public void quizInfo(String trailing) {
        System.out.println(subject + " - " + name
                + " | Type: " + type
                + " | Instructor: " + instructor.name
                + " | Items: " + questions.size()
                + " | Time: " + timeLimit + " min"
                + " | Deadline: " + formattedDeadline()
                + trailing);
    }
}
