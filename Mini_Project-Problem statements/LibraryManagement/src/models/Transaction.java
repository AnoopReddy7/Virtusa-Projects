package models;

import java.time.LocalDate;

public class Transaction {
    private int id;
    private int bookId;
    private int userId;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fineAmount;

    public Transaction(int id, int bookId, int userId, LocalDate issueDate, LocalDate dueDate, LocalDate returnDate, double fineAmount) {
        this.id = id;
        this.bookId = bookId;
        this.userId = userId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
        this.fineAmount = fineAmount;
    }

    public int getId() { return id; }
    public int getBookId() { return bookId; }
    public int getUserId() { return userId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
    public double getFineAmount() { return fineAmount; }
    public void setFineAmount(double fineAmount) { this.fineAmount = fineAmount; }

    public String toCSV() {
        return id + "," + bookId + "," + userId + "," + issueDate + "," + dueDate + "," + (returnDate == null ? "null" : returnDate) + "," + fineAmount;
    }

    public static Transaction fromCSV(String csv) {
        String[] parts = csv.split(",");
        return new Transaction(
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1]),
                Integer.parseInt(parts[2]),
                LocalDate.parse(parts[3]),
                LocalDate.parse(parts[4]),
                parts[5].equals("null") ? null : LocalDate.parse(parts[5]),
                Double.parseDouble(parts[6])
        );
    }
}
