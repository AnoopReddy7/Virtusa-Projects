# Library Management System

This is a core Java project built to automate basic library operations such as adding books, registering users, issuing and returning books, and calculating late fines.

## Project Structure

This project follows a **Professional Multi-Package Object-Oriented Architecture**:
- `src/models/`: Contains the data classes (`Book`, `User`, `Transaction`).
- `src/services/`: Contains `LibraryManager`, which handles all the business logic.
- `src/utils/`: Contains `FileHandler` for reading and writing data safely.
- `src/Main.java`: The entry point that runs the interactive console menu.
- `data/`: Contains persistent text files (`books.txt`, `users.txt`, `transactions.txt`) that store the application's state.

## Features
- **Add Book:** Add new books to the library inventory.
- **Register User:** Register new library members.
- **Issue Book:** Assign an available book to a registered user with a 14-day borrowing period.
- **Return Book:** Return an issued book and automatically calculate fines if it is returned past its due date.
- **Search Books:** Search for books by title or author.

## Tools and Concepts Used
- **Core Java (OOP Concepts):**
  - **Encapsulation:** Data and methods are grouped inside models, and logic is encapsulated in services.
  - **Separation of Concerns:** Business logic is kept separate from Data I/O and UI logic.
- **Java Collections Framework:** Used `ArrayList` to manage collections of books, users, and transactions.
- **File I/O (`java.io`):** Used `Scanner`, `FileWriter`, and `PrintWriter` for data persistence.
- **Date and Time API:** Used `LocalDate` and `ChronoUnit` to dynamically calculate late fines.

## How to Run
1. Open your terminal or command prompt.
2. Navigate to the `LibraryManagement` project folder.
3. Compile the Java files (this will put the compiled class files in a new `out` directory):
   ```bash
   javac -d out src/models/*.java src/utils/*.java src/services/*.java src/Main.java
   ```
4. Run the compiled program from the `out` directory:
   ```bash
   java -cp out Main
   ```
5. Follow the on-screen console menu to manage your library!

## Screenshots
*(Add screenshots of your console running the program here before submitting your project)*
