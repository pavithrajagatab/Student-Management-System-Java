import java.util.ArrayList;

public class StudentManager {
    ArrayList<Student> students = new ArrayList<>();

    // Add a new student
    public void addStudent(int id, String name, String course, double marks) {
        if (findStudent(id) != null) {
            System.out.println("A student with this ID already exists.");
            return;
        }
        students.add(new Student(id, name, course, marks));
        System.out.println("Student added successfully.");
    }

    // Show all students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            s.display();
        }
    }

    // Find a student by ID (returns null if not found)
    public Student findStudent(int id) {
        for (Student s : students) {
            if (s.id == id) {
                return s;
            }
        }
        return null;
    }

    // Search and show one student
    public void searchStudent(int id) {
        Student s = findStudent(id);
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            s.display();
        }
    }

    // Update a student's course and marks
    public void updateStudent(int id, String newCourse, double newMarks) {
        Student s = findStudent(id);
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            s.course = newCourse;
            s.marks = newMarks;
            System.out.println("Student updated successfully.");
        }
    }

    // Delete a student
    public void deleteStudent(int id) {
        Student s = findStudent(id);
        if (s == null) {
            System.out.println("Student not found.");
        } else {
            students.remove(s);
            System.out.println("Student deleted successfully.");
        }
    }
}