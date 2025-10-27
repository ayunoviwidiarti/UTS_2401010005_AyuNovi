public class Main {
    public static void main(String[] args) {
        System.out.println("===== Class, Object, dan Encapsulation =====");
        Course oop = new Course("Object Oriented Programming", -3, "Ibu Ayu");
        oop.displayInfo();

        System.out.println("\n===== Aggregation antara Student dan Course =====");
        Student s1 = new Student("Novi", "2401010005");
        Course db = new Course("Database", 2, "Pak Made");
        s1.addCourse(oop);
        s1.addCourse(db);
        s1.displayStudentInfo();

        System.out.println("\n===== Inheritance dan Polymorphism =====");
        Person[] people = {
                new Student("Ayu", "2401010006"),
                new Lecturer("Ibu Ayu", "Pemrograman OOP")
        };
        for (Person p : people) {
            p.introduce();
        }

        System.out.println("\n===== Abstract Class & Interface =====");
        Gradable exam = new Exam(90);
        Gradable assignment = new Assignment(75);
        System.out.println("Exam Grade: " + exam.getGrade());
        System.out.println("Assignment Grade: " + assignment.getGrade());
    }
}
