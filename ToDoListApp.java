import java.util.ArrayList;
import java.util.Scanner;

public class ToDoListApp {

    static ArrayList<String> tasks = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- To-Do List ---");
            System.out.println("1. Add Task");
            System.out.println("2. Mark Task as Done");
            System.out.println("3. Delete Task");
            System.out.println("4. View All Tasks");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();  

            switch (choice) {
                case 1: addTask(); break;
                case 2: markDone(); break;
                case 3: deleteTask(); break;
                case 4: viewTasks(); break;
                case 5: 
                    System.out.println("Exiting...");
                    return;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    static void addTask() {
        System.out.print("Enter task description: ");
        String task = sc.nextLine();
        tasks.add("[ ] " + task);
        System.out.println("Task added successfully.");
    }

    static void markDone() {
        viewTasks();
        System.out.print("Enter task number to mark as done: ");
        int num = sc.nextInt() - 1;

        if (num >= 0 && num < tasks.size()) {
            String t = tasks.get(num);
            t = t.replace("[ ]", "[✔]");
            tasks.set(num, t);
            System.out.println("Task marked as done.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    static void deleteTask() {
        viewTasks();
        System.out.print("Enter task number to delete: ");
        int num = sc.nextInt() - 1;

        if (num >= 0 && num < tasks.size()) {
            tasks.remove(num);
            System.out.println("Task deleted.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    static void viewTasks() {
        System.out.println("\n--- To-Do List ---");
        int i = 1;
        for (String t : tasks) {
            System.out.println(i + ". " + t);
            i++;
        }
    }
}
