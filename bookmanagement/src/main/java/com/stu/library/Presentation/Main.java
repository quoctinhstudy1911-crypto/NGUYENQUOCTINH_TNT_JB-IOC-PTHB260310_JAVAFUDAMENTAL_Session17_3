package com.stu.library.Presentation;

import com.stu.library.entity.Book;
import com.stu.library.service.BookService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc =
            new Scanner(System.in);

    private static final BookService service =
            new BookService();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== LIBRARY =====");

            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. Delete Book");
            System.out.println("4. Find By Author");
            System.out.println("5. List All");
            System.out.println("6. Exit");

            try {

                int choice =
                        Integer.parseInt(
                                sc.nextLine());

                switch (choice) {

                    case 1 -> addBook();

                    case 2 -> updateBook();

                    case 3 -> deleteBook();

                    case 4 -> findByAuthor();

                    case 5 -> listBooks();

                    case 6 -> System.exit(0);

                    default ->
                            System.out.println(
                                    "Invalid choice");
                }

            } catch (Exception e) {

                System.out.println(
                        "Please input number");
            }
        }
    }

    private static void addBook() {

        try {

            System.out.print("Title: ");
            String title =
                    sc.nextLine();

            System.out.print("Author: ");
            String author =
                    sc.nextLine();

            System.out.print("Year: ");
            int year =
                    Integer.parseInt(
                            sc.nextLine());

            System.out.print("Price: ");
            BigDecimal price =
                    new BigDecimal(
                            sc.nextLine());

            Book book =
                    new Book(
                            null,
                            title,
                            author,
                            year,
                            price
                    );

            service.addBook(book);

        } catch (Exception e) {

            System.out.println(
                    "Invalid input!");
        }
    }

    private static void updateBook() {

        try {

            System.out.print("ID: ");
            long id =
                    Long.parseLong(
                            sc.nextLine());

            System.out.print("Title: ");
            String title =
                    sc.nextLine();

            System.out.print("Author: ");
            String author =
                    sc.nextLine();

            System.out.print("Year: ");
            int year =
                    Integer.parseInt(
                            sc.nextLine());

            System.out.print("Price: ");
            BigDecimal price =
                    new BigDecimal(
                            sc.nextLine());

            Book book =
                    new Book(
                            null,
                            title,
                            author,
                            year,
                            price
                    );

            service.updateBook(
                    id,
                    book
            );

        } catch (Exception e) {

            System.out.println(
                    "Invalid input!");
        }
    }

    private static void deleteBook() {

        try {

            System.out.print("ID: ");

            long id =
                    Long.parseLong(
                            sc.nextLine());

            service.deleteBook(id);

        } catch (Exception e) {

            System.out.println(
                    "Invalid ID");
        }
    }

    private static void findByAuthor() {

        System.out.print(
                "Author: ");

        String author =
                sc.nextLine();

        List<Book> books =
                service.findBooksByAuthor(
                        author
                );

        books.forEach(
                System.out::println
        );
    }

    private static void listBooks() {

        List<Book> books =
                service.listAllBooks();

        System.out.printf(
                "%-5s %-30s %-25s %-10s %-10s%n",
                "ID",
                "TITLE",
                "AUTHOR",
                "YEAR",
                "PRICE"
        );

        books.forEach(
                System.out::println
        );
    }
}