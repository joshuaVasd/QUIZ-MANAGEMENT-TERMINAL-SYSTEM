public class User {
		String name;
		String id;
		String password;
		String role; // "ADMIN", "INSTRUCTOR", "STUDENT"

		// Creates a user account with name, ID, password, and role
		User(String name, String id, String password, String role) {
			this.name = name;
			this.id = id;
			this.password = password;
			this.role = role;
		}

		// Prints the user's ID, name, and role
		public void userInfo() {
			System.out.println("ID: " + id + " | Name: " + name + " | Role: " + role);
		}
	}