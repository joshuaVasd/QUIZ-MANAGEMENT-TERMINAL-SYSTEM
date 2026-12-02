import java.util.ArrayList;
public class Student extends User {
		String course;
		int Year;
		char Block;
		ArrayList<QuizGrade> grades = new ArrayList<>();

		// Creates a student account with the STUDENT role and course/year/block details
		Student(String name, String id, String password, String course, int Year, char Block) {
			super(name, id, password, "STUDENT");
			this.course = course;
			this.Year = Year;
			this.Block = Block;
		}

		// Returns the student's formatted block label (e.g. "BSIT 2-D")
		public String getBlockLabel() {
			return course + " " + Year + "-" + Block;
		}

		// Prints the student's info including their block label
		@Override
		public void userInfo() {
			System.out.println("ID: " + id + " | Name: " + name + " | Role: " + role + " | " + getBlockLabel());
		}

		// Records a completed quiz grade for this student
        public void addQuizGrade(QuizGrade grade){
            grades.add(grade);
        }
}