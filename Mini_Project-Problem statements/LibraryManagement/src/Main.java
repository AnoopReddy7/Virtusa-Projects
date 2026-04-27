import services.LibraryManager;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=========================================");
        System.out.println("  Welcome to Library Management System   ");
        System.out.println("=========================================");

        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Register User");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Show All Books");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the bad input
                continue;
            }

            switch (choice) {
                case 1:
                    manager.addBook(scanner);
                    break;
                case 2:
                    manager.registerUser(scanner);
                    break;
                case 3:
                    manager.issueBook(scanner);
                    break;
                case 4:
                    manager.returnBook(scanner);
                    break;
                case 5:
                    manager.searchBook(scanner);
                    break;
                case 6:
                    manager.showAllBooks();
                    break;
                case 7:
                    running = false;
                    manager.saveData();
                    System.out.println("Exiting system. Data saved successfully.");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
        scanner.close();
    }
}
