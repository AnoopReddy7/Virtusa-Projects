package services;

import models.Book;
import models.Transaction;
import models.User;
import utils.FileHandler;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibraryManager {
    private static final double FINE_PER_DAY = 10.0;

    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Transaction> transactions = new ArrayList<>();

    public LibraryManager() {
        FileHandler.setupDataFolder();
        FileHandler.loadData(books, users, transactions);
    }

    public void saveData() {
        FileHandler.saveData(books, users, transactions);
    }

    public void addBook(Scanner scanner) {
        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine().replace(",", " ");
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().replace(",", " ");

        int newId = books.isEmpty() ? 1 : books.get(books.size() - 1).getId() + 1;
        Book newBook = new Book(newId, title, author, false);
        books.add(newBook);
        saveData();
        System.out.println("Book added successfully! Book ID: " + newId);
    }

    public void registerUser(Scanner scanner) {
        System.out.print("Enter User Name: ");
        String name = scanner.nextLine().replace(",", " ");
        System.out.print("Enter Contact Info: ");
        String contact = scanner.nextLine().replace(",", " ");

        int newId = users.isEmpty() ? 1 : users.get(users.size() - 1).getId() + 1;
        User newUser = new User(newId, name, contact);
        users.add(newUser);
        saveData();
        System.out.println("User registered successfully! User ID: " + newId);
    }

    public void issueBook(Scanner scanner) {
        System.out.print("Enter User ID: ");
        int userId = scanner.nextInt();
        System.out.print("Enter Book ID: ");
        int bookId = scanner.nextInt();

        User user = findUserById(userId);
        Book book = findBookById(bookId);

        if (user == null) {
            System.out.println("Error: User not found!");
            return;
        }
        if (book == null) {
            System.out.println("Error: Book not found!");
            return;
        }
        if (book.isIssued()) {
            System.out.println("Error: Book is already issued to someone else!");
            return;
        }

        book.setIssued(true);
        int newId = transactions.isEmpty() ? 1 : transactions.get(transactions.size() - 1).getId() + 1;

        LocalDate issueDate = LocalDate.now();
        LocalDate dueDate = issueDate.plusDays(14);

        Transaction t = new Transaction(newId, bookId, userId, issueDate, dueDate, null, 0.0);
        transactions.add(t);
        saveData();

        System.out.println("Book issued successfully!");
        System.out.println("Due Date is: " + dueDate);
    }

    public void returnBook(Scanner scanner) {
        System.out.print("Enter Book ID to return: ");
        int bookId = scanner.nextInt();

        Book book = findBookById(bookId);
        if (book == null) {
            System.out.println("Error: Book not found!");
            return;
        }
        if (!book.isIssued()) {
            System.out.println("Error: This book is not currently issued!");
            return;
        }

        Transaction activeTransaction = null;
        for (Transaction t : transactions) {
            if (t.getBookId() == bookId && t.getReturnDate() == null) {
                activeTransaction = t;
                break;
            }
        }

        if (activeTransaction != null) {
            book.setIssued(false);
            activeTransaction.setReturnDate(LocalDate.now());

            if (activeTransaction.getReturnDate().isAfter(activeTransaction.getDueDate())) {
                long daysLate = ChronoUnit.DAYS.between(activeTransaction.getDueDate(), activeTransaction.getReturnDate());
                activeTransaction.setFineAmount(daysLate * FINE_PER_DAY);
                System.out.println("Book returned LATE! Days late: " + daysLate);
                System.out.println("Total Fine: " + activeTransaction.getFineAmount() + " rupees.");
            } else {
                System.out.println("Book returned on time. No fine.");
            }
            saveData();
        } else {
            System.out.println("Error: Transaction record not found.");
        }
    }

    public void searchBook(Scanner scanner) {
        System.out.print("Enter book title or author to search: ");
        String query = scanner.nextLine().toLowerCase();

        boolean found = false;
        System.out.println("\nSearch Results:");
        System.out.println("ID\tStatus\t\tTitle - Author");
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(query) || b.getAuthor().toLowerCase().contains(query)) {
                System.out.println(b.getId() + "\t" + (b.isIssued() ? "[ISSUED]" : "[AVAILABLE]") + "\t" + b.getTitle() + " - " + b.getAuthor());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books found matching your search.");
        }
    }

    public void showAllBooks() {
        System.out.println("\nAll Books in Library:");
        System.out.println("ID\tStatus\t\tTitle - Author");
        if (books.isEmpty()) {
            System.out.println("The library is currently empty.");
        } else {
            for (Book b : books) {
                System.out.println(b.getId() + "\t" + (b.isIssued() ? "[ISSUED]" : "[AVAILABLE]") + "\t" + b.getTitle() + " - " + b.getAuthor());
            }
        }
    }

    private Book findBookById(int id) {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        return null;
    }

    private User findUserById(int id) {
        for (User u : users) {
            if (u.getId() == id) return u;
        }
        return null;
    }
}
