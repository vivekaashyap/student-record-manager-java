import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            runMenu(sc);
        } catch (NoSuchElementException e) {
            // Input ended before the user chose Exit.
            System.out.println("\nInput ended. Exiting...");
        }
    }

    private static void runMenu(Scanner sc) {
        StudentManager manager = new StudentManager();
        manager.loadFromFile();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            int choice = readInt(sc, "Enter choice: ");

            switch (choice) {
                case 1:
                    int id = readId(sc, "Enter ID: ");
                    if (manager.searchStudent(id) != null) {
                        System.out.println("Student ID already exists!");
                        break;
                    }

                    String name = readText(sc, "Enter Name: ");
                    int age = readAge(sc, "Enter Age: ");
                    String course = readText(sc, "Enter Course: ");
                    double cgpa = readCgpa(sc, "Enter CGPA: ");

                    manager.addStudent(new Student(id, name, age, course, cgpa));
                    manager.saveToFile();
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    int searchId = readId(sc, "Enter Student ID: ");
                    Student found = manager.searchStudent(searchId);
                    if (found != null) {
                        System.out.println(found);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    int updateId = readId(sc, "Enter Student ID: ");
                    if (manager.searchStudent(updateId) == null) {
                        System.out.println("Student not found.");
                        break;
                    }

                    String newName = readText(sc, "New Name: ");
                    int newAge = readAge(sc, "New Age: ");
                    String newCourse = readText(sc, "New Course: ");
                    double newCgpa = readCgpa(sc, "New CGPA: ");

                    manager.updateStudent(updateId, newName, newAge, newCourse, newCgpa);
                    manager.saveToFile();
                    break;

                case 5:
                    int deleteId = readId(sc, "Enter Student ID: ");
                    manager.deleteStudent(deleteId);
                    manager.saveToFile();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static String readText(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (Student.isValidText(value)) {
                return value;
            }
            System.out.println("This field cannot be empty or contain a comma.");
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static int readId(Scanner sc, String prompt) {
        while (true) {
            int id = readInt(sc, prompt);
            if (Student.isValidId(id)) {
                return id;
            }
            System.out.println("ID must be positive.");
        }
    }

    private static int readAge(Scanner sc, String prompt) {
        while (true) {
            int age = readInt(sc, prompt);
            if (Student.isValidAge(age)) {
                return age;
            }
            System.out.println("Age must be between 1 and 120.");
        }
    }

    private static double readCgpa(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double cgpa = Double.parseDouble(sc.nextLine().trim());
                if (Student.isValidCgpa(cgpa)) {
                    return cgpa;
                }
                System.out.println("CGPA must be between 0 and 10.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
