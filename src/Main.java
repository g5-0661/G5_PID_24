import java.util.ArrayList;

public class Main {
    static StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Student Registration");
            System.out.println("2. View/Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Class Management");
            System.out.println("6. View All Students");
            System.out.println("7. Exit");

            int choice = Input.number("Enter choice: ");

            switch (choice) {
                case 1: addStudent(); break;
                case 2: searchStudent(); break;
                case 3: updateStudent(); break;
                case 4: deleteStudent(); break;
                case 5: classManagement(); break;
                case 6: showAllStudents(); break;
                case 7:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void addStudent() {
        System.out.println("\n--- Student Registration ---");
        String name = Input.text("Name: ");
        String email = Input.text("Email: ");
        String phone = Input.text("Phone: ");
        String dob = Input.text("Date of birth (YYYY-MM-DD): ");
        String admission = Input.text("Admission date (YYYY-MM-DD): ");
        double fee = Input.decimal("Total course fee: ");

        Student student = new Student(name, email, phone, dob, admission, fee);
        int id = dao.addStudent(student);

        if (id != -1) System.out.println("Student added. Student ID: " + id);
    }

    static void searchStudent() {
        int id = Input.number("Enter student ID: ");
        Student student = dao.getStudent(id);

        if (student == null) System.out.println("Student not found.");
        else student.display();
    }

    static void updateStudent() {
        int id = Input.number("Enter student ID: ");
        Student oldStudent = dao.getStudent(id);

        if (oldStudent == null) {
            System.out.println("Student not found.");
            return;
        }

        String name = Input.text("New name: ");
        String email = Input.text("New email: ");
        String phone = Input.text("New phone: ");

        if (dao.updateStudent(id, name, email, phone))
            System.out.println("Student updated.");
        else
            System.out.println("Update failed.");
    }

    static void deleteStudent() {
        int id = Input.number("Enter student ID: ");
        if (dao.deleteStudent(id)) System.out.println("Student deleted.");
        else System.out.println("Student not found or delete failed.");
    }

    static void classManagement() {
        int id = Input.number("Enter student ID: ");
        if (dao.getStudent(id) == null) {
            System.out.println("Student not found.");
            return;
        }

        String className = Input.text("Class name: ");
        String section = Input.text("Section: ");
        String rollNo = Input.text("Roll number: ");

        if (dao.saveClassDetails(id, className, section, rollNo))
            System.out.println("Class details saved.");
        else
            System.out.println("Could not save class details.");
    }

    static void showAllStudents() {
        ArrayList<Student> students = dao.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println("-------------------------");
            student.display();
        }
    }
}
