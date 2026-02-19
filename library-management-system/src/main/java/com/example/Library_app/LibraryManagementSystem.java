package com.example.Library_app;

import java.util.Scanner;

public class LibraryManagementSystem {
  private static void choose(){
        System.out.println("Welcome to Library Management System !!\n");
        System.out.println("1. Add new books");
        System.out.println("2. View all books");
        System.out.println("3. Issue book");
        System.out.println("4. Return book");
        System.out.println("5. Remove book");
        System.out.println("6. Exit");
        System.out.print("\nEnter your choice :");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            choose();
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    Book b = getBookDetails(sc);
                    bookService.addBook(b);
                }
                case 2 -> bookService.viewBook();
                case 3 -> {
                    System.out.print("Enter book ID: ");
                    int id = sc.nextInt();
                    bookService.issueBook(id);
                }
                case 4 -> {
                    System.out.print("Enter book ID: ");
                    int id = sc.nextInt();
                    bookService.returnBook(id);
                }
                case 5 -> {
                    System.out.print("Enter book ID: ");
                    int id = sc.nextInt();
                    bookService.removeBook(id);
                }
                case 6 -> {
                    System.out.println("Goodbye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private static Book getBookDetails(Scanner sc) {
        System.out.print("Enter book ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter title of book: ");
        String title = sc.nextLine();
        System.out.print("Enter author name of book: ");
        String author = sc.nextLine();
        System.out.print("Enter quantity of books: ");
        int quantity = sc.nextInt();
        int originalQuantity = quantity;  // Initially same as quantity
        return new Book(id, title, author, quantity, originalQuantity);
    }
}
