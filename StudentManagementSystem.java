import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        loadFromFile();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Delete Student by Roll No");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> addStudent(sc);
                case 2 -> viewStudents();
                case 3 -> searchStudent(sc);
                case 4 -> deleteStudent(sc);
                case 5 -> { saveToFile(); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // Add Student
    static void addStudent(Scanner sc) {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        students.add(new Student(roll, name, age));
        System.out.println("Student added.");
    }

    // View Students
    static void viewStudents() {
        System.out.println("\n--- List of Students ---");
        if (students.isEmpty()) System.out.println("No students found.");
        else students.forEach(System.out::println);
    }

    // Search
    static void searchStudent(Scanner sc) {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.getRollNo() == roll) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println("Not found.");
    }

    // Delete
    static void deleteStudent(Scanner sc) {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        students.removeIf(s -> s.getRollNo() == roll);
        System.out.println("Deleted (if exists).");
    }

    // Save to students.txt
    static void saveToFile() {
        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            for (Student s : students) {
                fw.write(s.getRollNo() + "," + s.getName() + "," + s.getAge() + "\n");
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // Load from students.txt
    static void loadFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                students.add(new Student(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2])
                ));
            }
        } catch (FileNotFoundException e) {
            // First run – no file
        } catch (Exception e) { e.printStackTrace(); }
    }
}
