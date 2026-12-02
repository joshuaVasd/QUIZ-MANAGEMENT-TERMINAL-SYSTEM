public class QuizGrade {
    Quiz quiz;
    int Grade;
    int total;

    // Creates a grade record linking a quiz with the earned score and total items
    QuizGrade(Quiz quiz, int Grade, int total) {
        this.quiz = quiz;
        this.Grade = Grade;
        this.total = total;
    }

    // Prints the quiz name, subject, and score out of total
    public void viewQuizGrade() {
        System.out.println(quiz.name + " (" + quiz.subject + ") : " + Grade + "/" + total);
    }
}
