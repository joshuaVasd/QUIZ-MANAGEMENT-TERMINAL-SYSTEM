import java.util.ArrayList;
public class Student extends User {
		String course;
		int Year;
		char Block;
		ArrayList<QuizGrade> grades = new ArrayList<>();

		Student(String name, String id, String password, String course, int Year, char Block) {
			super(name, id, password, "STUDENT");
			this.course = course;
			this.Year = Year;
			this.Block = Block;
		}

		public String getBlockLabel() {
			return course + " " + Year + "-" + Block;
		}

		@Override
		public void userInfo() {
			System.out.println("ID: " + id + " | Name: " + name + " | Role: " + role + " | " + getBlockLabel());
		}

        public void addQuizGrade(QuizGrade grade){
            grades.add(grade);
        }
}