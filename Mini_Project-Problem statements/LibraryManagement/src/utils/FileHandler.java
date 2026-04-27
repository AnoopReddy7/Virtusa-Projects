package utils;

import models.Book;
import models.Transaction;
import models.User;

import java.io.*;
import java.util.List;
import java.util.Scanner;

public class FileHandler {
    private static final String DATA_FOLDER = "data";
    private static final String BOOKS_FILE = DATA_FOLDER + "/books.txt";
    private static final String USERS_FILE = DATA_FOLDER + "/users.txt";
    private static final String TRANSACTIONS_FILE = DATA_FOLDER + "/transactions.txt";

    public static void setupDataFolder() {
        File folder = new File(DATA_FOLDER);
        if (!folder.exists()) {
            folder.mkdir();
        }
        try {
            new File(BOOKS_FILE).createNewFile();
            new File(USERS_FILE).createNewFile();
            new File(TRANSACTIONS_FILE).createNewFile();
        } catch (IOException e) {
            System.out.println("Error creating data files: " + e.getMessage());
        }
    }

    public static void loadData(List<Book> books, List<User> users, List<Transaction> transactions) {
        try {
            File booksFile = new File(BOOKS_FILE);
            if (booksFile.exists()) {
                Scanner bs = new Scanner(booksFile);
                while (bs.hasNextLine()) {
                    String line = bs.nextLine().trim();
                    if (!line.isEmpty()) books.add(Book.fromCSV(line));
                }
                bs.close();
            }

            File usersFile = new File(USERS_FILE);
            if (usersFile.exists()) {
                Scanner us = new Scanner(usersFile);
                while (us.hasNextLine()) {
                    String line = us.nextLine().trim();
                    if (!line.isEmpty()) users.add(User.fromCSV(line));
                }
                us.close();
            }

            File transactionsFile = new File(TRANSACTIONS_FILE);
            if (transactionsFile.exists()) {
                Scanner ts = new Scanner(transactionsFile);
                while (ts.hasNextLine()) {
                    String line = ts.nextLine().trim();
                    if (!line.isEmpty()) transactions.add(Transaction.fromCSV(line));
                }
                ts.close();
            }
        } catch (FileNotFoundException e) {
            System.out.println("Data files not found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    public static void saveData(List<Book> books, List<User> users, List<Transaction> transactions) {
        try {
            PrintWriter bw = new PrintWriter(new FileWriter(BOOKS_FILE));
            for (Book b : books) bw.println(b.toCSV());
            bw.close();

            PrintWriter uw = new PrintWriter(new FileWriter(USERS_FILE));
            for (User u : users) uw.println(u.toCSV());
            uw.close();

            PrintWriter tw = new PrintWriter(new FileWriter(TRANSACTIONS_FILE));
            for (Transaction t : transactions) tw.println(t.toCSV());
            tw.close();
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }
}
