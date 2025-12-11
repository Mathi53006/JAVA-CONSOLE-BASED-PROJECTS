import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagementSystem {

    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. View All Books");
            System.out.println("5. View Issued Books");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addBook();
                    break;

                case 2:
                    issueBook();
                    break;

                case 3:
                    returnBook();
                    break;

                case 4:
                    viewAllBooks();
                    break;

                case 5:
                    viewIssuedBooks();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // 1. Add Book
    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books.add(new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    // 2. Issue Book
    static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                if (b.isIssued) {
                    System.out.println("Book already issued!");
                } else {
                    b.isIssued = true;
                    System.out.println("Book issued successfully!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // 3. Return Book
    static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();

        for (Book b : books) {
            if (b.id == id) {
                if (!b.isIssued) {
                    System.out.println("Book is not issued!");
                } else {
                    b.isIssued = false;
                    System.out.println("Book returned!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // 4. View All Books
    static void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }
        for (Book b : books) {
            System.out.println(b);
        }
    }

    // 5. View Issued Books
    static void viewIssuedBooks() {
        boolean found = false;
        for (Book b : books) {
            if (b.isIssued) {
                System.out.println(b);
                found = true;
            }
        }
        if (!found) System.out.println("No issued books!");
    }
}
