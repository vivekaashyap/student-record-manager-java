import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class StudentManager {

    private final ArrayList<Student> students = new ArrayList<>();
    private final ArrayList<String> invalidLines = new ArrayList<>();

    public void saveToFile() {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("students.txt"))) {

            for (Student s : students) {

                writer.write(
                        s.getId() + ","
                        + s.getName() + ","
                        + s.getAge() + ","
                        + s.getCourse() + ","
                        + s.getCgpa());

                writer.newLine();
            }

            // Saving rewrites the whole file, so keep skipped lines as raw text.
            for (String line : invalidLines) {
                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public void loadFromFile() {

        try (BufferedReader reader = new BufferedReader(
                new FileReader("students.txt"))) {

            students.clear();
            invalidLines.clear();
            int lineNumber = 0;
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                Student student = parseStudent(line);
                if (student == null) {
                    invalidLines.add(line);
                    System.out.println("Warning: Invalid line " + lineNumber
                            + " in students.txt. Skipped but kept on save.");
                } else {
                    students.add(student);
                }
            }

        } catch (IOException e) {

            System.out.println(
                    "No saved data found.");
        }
    }

    private Student parseStudent(String line) {
        // Keep trailing empty fields so a missing CGPA is detected too.
        String[] parts = line.split(",", -1);
        if (parts.length != 5) {
            return null;
        }

        String name = parts[1];
        String course = parts[3];
        if (!Student.isValidText(name) || !Student.isValidText(course)) {
            return null;
        }

        try {
            int id = Integer.parseInt(parts[0].trim());
            int age = Integer.parseInt(parts[2].trim());
            double cgpa = Double.parseDouble(parts[4].trim());
            if (!Student.isValidId(id) || !Student.isValidAge(age) || !Student.isValidCgpa(cgpa)) {
                return null;
            }
            return new Student(id, name, age, course, cgpa);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public void addStudent(Student student) {

        if (searchStudent(student.getId()) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(student);
        System.out.println("Student added successfully.");
    }

    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    public Student searchStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    public void deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        students.remove(student);
        System.out.println("Student deleted successfully.");
    }

    public void updateStudent(int id,
            String name,
            int age,
            String course,
            double cgpa) {

        Student student = searchStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        student.setCgpa(cgpa);

        System.out.println("Student updated successfully.");
    }
}
