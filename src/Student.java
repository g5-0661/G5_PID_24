public class Student {
    private int studentId;
    private String name;
    private String email;
    private String phone;
    private String dateOfBirth;
    private String admissionDate;
    private String className;
    private String section;
    private String rollNo;
    private double totalFee;

    public Student(String name, String email, String phone,
                   String dateOfBirth, String admissionDate, double totalFee) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.admissionDate = admissionDate;
        this.totalFee = totalFee;
    }

    public Student(int studentId, String name, String email, String phone,
                   String dateOfBirth, String admissionDate,
                   String className, String section, String rollNo, double totalFee) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.dateOfBirth = dateOfBirth;
        this.admissionDate = admissionDate;
        this.className = className;
        this.section = section;
        this.rollNo = rollNo;
        this.totalFee = totalFee;
    }

    public int getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getDateOfBirth() { return dateOfBirth; }
    public String getAdmissionDate() { return admissionDate; }
    public String getClassName() { return className; }
    public String getSection() { return section; }
    public String getRollNo() { return rollNo; }
    public double getTotalFee() { return totalFee; }

    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setClassName(String className) { this.className = className; }
    public void setSection(String section) { this.section = section; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public void display() {
        System.out.println("\nStudent ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Admission Date: " + admissionDate);
        System.out.println("Class: " + className);
        System.out.println("Section: " + section);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Total Fee: " + totalFee);
    }
}
