public class QuizGrade {
    Quiz quiz;
    int Grade;
    int total;

    QuizGrade(Quiz quiz, int Grade, int total) {
        this.quiz = quiz;
        this.Grade = Grade;
        this.total = total;
    }

    public void viewQuizGrade() {
        System.out.println(quiz.name + " (" + quiz.subject + ") : " + Grade + "/" + total);
    }
}
