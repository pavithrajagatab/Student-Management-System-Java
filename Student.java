public class Student {
    int id;
    String name;
    String course;
    double marks;

    // Constructor: runs when we create a new student
    public Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    // Prints the student's details
    public void display() {
        System.out.println(id + " | " + name + " | " + course + " | " + marks);
    }
}