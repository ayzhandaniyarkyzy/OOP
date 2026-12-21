package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("1984", 1949, "George Orwell", true);
        Book book2 = new Book("Harry Potter", 1997, "J.K. Rowling", true);
        Book book3 = new Book("The Hobbit", 1937, "J.R.R. Tolkien", true);
        System.out.println("Total books: " + Book.getBookCount());
        System.out.println(book1.getName());
        System.out.println(book1.getYear());
        System.out.println(book1.getAuthor());

        System.out.println("library.Book age: "
                + book1.calculateAge(2026));

        System.out.println(book1.getAvailable());

        book1.borrowBook();
        System.out.println(book1.getAvailable());

        System.out.println("\n=== READER ===");

        Reader reader1 = new Reader("Aizhan", 17, 0);

        System.out.println(reader1.getName());
        System.out.println(reader1.getAge());
        System.out.println(reader1.getBooksBorrowed());

        System.out.println("Can borrow: " + reader1.canBorrow());

        reader1.borrowBook();

        System.out.println("Books borrowed: " + reader1.getBooksBorrowed());


        System.out.println("\n=== LIBRARIAN ===");

        Librarian librarian1 = new Librarian("Anna", 5, 250000);

        System.out.println("Name: " + librarian1.getName());
        System.out.println("Experience: " + librarian1.getExperience());
        System.out.println("Salary: " + librarian1.getSalary());

        System.out.println("Annual salary: "
                + librarian1.calculateAnnualSalary());

        librarian1.increaseSalary(50000);

        System.out.println("New salary: " + librarian1.getSalary());

        System.out.println("\n=== ALL BOOKS ===");

        Book[] books = {book1, book2, book3};
        for (int i = 0; i < books.length; i++) {
            System.out.println("Name: " + books[i].getName());
            System.out.println("Year: " + books[i].getYear());
            System.out.println("Author: " + books[i].getAuthor());
            System.out.println("Available: " + books[i].getAvailable());
            System.out.println("----------------");
        }

        Scanner scanner = new Scanner(System.in);
        Reader reader2 = new Reader();

        System.out.println(reader2.getBooksBorrowed());

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("Enter number of borrowed books: ");
        int booksBorrowed = scanner.nextInt();

        reader2.setName(name);
        reader2.setAge(age);
        reader2.setBooksBorrowed(booksBorrowed);

        System.out.println("After modification:");
        System.out.println(reader2.getName());
        System.out.println(reader2.getAge());
        System.out.println(reader2.getBooksBorrowed());

        scanner.close();
    }
}