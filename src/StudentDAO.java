import java.sql.*;
import java.util.ArrayList;

public class StudentDAO {

    // Add a new student to the database.
    public int addStudent(Student student) {
        String sql = "INSERT INTO students(name,email,phone,date_of_birth,admission_date,total_fee) VALUES(?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPhone());
            ps.setDate(4, Date.valueOf(student.getDateOfBirth()));
            ps.setDate(5, Date.valueOf(student.getAdmissionDate()));
            ps.setDouble(6, student.getTotalFee());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Could not add student: " + e.getMessage());
        }
        return -1;
    }

    // Search for one student using student ID.
    public Student getStudent(int id) {
        String sql = "SELECT * FROM students WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return makeStudent(rs);
            }
        } catch (SQLException e) {
            System.out.println("Could not find student: " + e.getMessage());
        }
        return null;
    }

    // Get all students.
    public ArrayList<Student> getAllStudents() {
        ArrayList<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY student_id";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) students.add(makeStudent(rs));
        } catch (SQLException e) {
            System.out.println("Could not load students: " + e.getMessage());
        }
        return students;
    }

    // Update basic student details.
    public boolean updateStudent(int id, String name, String email, String phone) {
        String sql = "UPDATE students SET name=?, email=?, phone=? WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Could not update student: " + e.getMessage());
            return false;
        }
    }

    // Delete a student using student ID.
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Could not delete student: " + e.getMessage());
            return false;
        }
    }

    // Save class, section and roll number.
    public boolean saveClassDetails(int id, String className, String section, String rollNo) {
        String sql = "UPDATE students SET class_name=?, section=?, roll_no=? WHERE student_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, className);
            ps.setString(2, section);
            ps.setString(3, rollNo);
            ps.setInt(4, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Could not save class details: " + e.getMessage());
            return false;
        }
    }

    private Student makeStudent(ResultSet rs) throws SQLException {
        return new Student(
            rs.getInt("student_id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("phone"),
            rs.getDate("date_of_birth").toString(),
            rs.getDate("admission_date").toString(),
            rs.getString("class_name"),
            rs.getString("section"),
            rs.getString("roll_no"),
            rs.getDouble("total_fee")
        );
    }
}
