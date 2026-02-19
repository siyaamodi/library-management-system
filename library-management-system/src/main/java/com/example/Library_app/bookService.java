package com.example.Library_app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.Timestamp;


public class bookService {
    public static final String url = "jdbc:mysql://localhost:3306/testdb";
    public static final String user = "root";
    public static final String password = "siyamodi@7492";

    // Add new book with original_quantity
    public static void addBook(Book newBook) {
        String sql = "INSERT INTO books(book_id, title, author, quantity, original_quantity) VALUES(?,?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1,newBook.getBookId());
            pst.setString(2, newBook.getTitle());
            pst.setString(3, newBook.getAuthor());
            pst.setInt(4, newBook.getQuantity());
            pst.setInt(5, newBook.getQuantity());


            int row = pst.executeUpdate();
            if (row > 0) {
                System.out.println("Book added successfully !!");
            }
        } catch (SQLException e) {
            System.out.println("Error while adding book: " + e.getMessage());
        }
    }

    // View all books with issue and return date/time
    public static void viewBook() {
        String sql = "SELECT * FROM books";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (!rs.isBeforeFirst()) { // Checks if ResultSet has no rows
                System.out.println("\nNo books found in the library!");
                return;
            }

            System.out.println("\nList of Books:");
                while (rs.next()) {
                    int bookId = rs.getInt("book_id");
                    String title = rs.getString("title");
                    String author = rs.getString("author");
                    int quantity = rs.getInt("quantity");
                    int originalQuantity = rs.getInt("original_quantity");

                    int issuedCopies = rs.getInt("original_quantity") - rs.getInt("quantity");

                    Timestamp issueDate = rs.getTimestamp("issue_date");
                    Timestamp returnDate = rs.getTimestamp("return_date");

                    System.out.println("Book ID: " + bookId);
                    System.out.println("Book Title: " + title);
                    System.out.println("Book Author: " + author);
                    System.out.println("Available Quantity: " + quantity);
                    System.out.println("Total Quantity: " + originalQuantity);
                    System.out.println("Issued Copies: " + issuedCopies);
                    System.out.println("Last Issue Date and time : " + (issueDate != null ? issueDate : "Not issued yet"));
                    System.out.println("Last Return Date and time : " + (returnDate != null ? returnDate : "Not returned yet"));
                    System.out.println("-----------------------------------------");
                }
        } catch (SQLException e) {
            System.out.println("Error!! " + e.getMessage());
        }
    }

    // Issue book: reduce quantity by 1, update issue_date
    public static void issueBook(int id) {
        String checkSql = "SELECT quantity FROM books WHERE book_id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement check = conn.prepareStatement(checkSql)) {

            check.setInt(1, id);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                int qty = rs.getInt("quantity");
                if (qty > 0) {
                    try (PreparedStatement update = conn.prepareStatement(
                            "UPDATE books SET quantity = quantity - 1, issue_date = NOW() WHERE book_id = ?")) {
                        update.setInt(1, id);
                        update.executeUpdate();
                    }
                    System.out.println("Book issued successfully !!");
                } else {
                    System.out.println("Book is not available !!");
                }
            } else {
                System.out.println("Book not found !!");
            }
        } catch (SQLException e) {
            System.out.println("Error !! " + e.getMessage());
        }
    }

    // Return book: increase quantity by 1, update return_date
    public static void returnBook(int id) {
        String checkSql = "SELECT quantity, original_quantity FROM books WHERE book_id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement check = conn.prepareStatement(checkSql)) {

            check.setInt(1, id);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                int qty = rs.getInt("quantity");
                int originalQty = rs.getInt("original_quantity");

                if (qty < originalQty) {
                    try (PreparedStatement update = conn.prepareStatement(
                            "UPDATE books SET quantity = quantity + 1, return_date = NOW() WHERE book_id = ?")) {
                        update.setInt(1, id);
                        update.executeUpdate();
                    }
                    System.out.println("Book returned successfully !!");
                } else {
                    System.out.println("All copies are already in the library!");
                }
            } else {
                System.out.println("Book not found !!");
            }
        } catch (SQLException e) {
            System.out.println("Error !! " + e.getMessage());
        }
    }

    // Remove book by ID
    public static void removeBook(int id) {
        String sql = "DELETE FROM books WHERE book_id = ?";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement delete = conn.prepareStatement(sql)) {

            delete.setInt(1, id);
            int row = delete.executeUpdate();
            System.out.println(row > 0 ? "Book removed successfully !!" : "Book not found !!");
        } catch (SQLException e) {
            System.out.println("Error!! " + e.getMessage());
        }
    }
}
