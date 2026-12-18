import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    // Keeps asking until the user types a valid whole number
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Keeps asking until the user types a valid decimal number
    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\n===== Student Management =====");
            System.out.println("1. Add student");
            System.out.println("2. View all students");
            System.out.println("3. Search student");
            System.out.println("4. Update student");
            System.out.println("5. Delete student");
            System.out.println("6. Exit");

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1: {
                    int id = readInt("Student ID: ");
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Course: ");
                    String course = sc.nextLine();
                    double marks = readDouble("Marks: ");
                    manager.addStudent(id, name, course, marks);
                    break;
                }
                case 2:
                    manager.viewStudents();
                    break;
                case 3:
                    manager.searchStudent(readInt("Student ID to search: "));
                    break;
                case 4: {
                    int id = readInt("Student ID to update: ");
                    System.out.print("New course: ");
                    String course = sc.nextLine();
                    double marks = readDouble("New marks: ");
                    manager.updateStudent(id, course, marks);
                    break;
                }
                case 5:
                    manager.deleteStudent(readInt("Student ID to delete: "));
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}