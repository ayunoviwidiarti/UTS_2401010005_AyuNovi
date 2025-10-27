import java.util.ArrayList;

// Soal 3 - Aggregation (Relationship antar class) dan juga turunan dari Person
public class Student extends Person {
    private String studentId;
    private ArrayList<Course> courses;

    public Student(String name, String studentId) {
        super(name);
        this.studentId = studentId;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void displayStudentInfo() {
        System.out.println("=== Student Information ===");
        System.out.println("Name: " + name);
        System.out.println("Student ID: " + studentId);
        System.out.println("Courses Enrolled:");
        for (Course c : courses) {
            c.displayInfo();
            System.out.println("--------------------");
        }
    }

    @Override
    public void introduce() {
        System.out.println("Saya mahasiswa bernama " + name + " dengan NIM " + studentId);
    }
}
