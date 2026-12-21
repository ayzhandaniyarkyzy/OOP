public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("1984", 1949, "George Orwell", true);
        Book book2 = new Book("Harry Potter", 1997, "J.K. Rowling", true);
        Book book3 = new Book("The Hobbit", 1937, "J.R.R. Tolkien", true);
        System.out.println("Total books: " + Book.getBookCount());
        System.out.println(book1.getName());
        System.out.println(book1.getYear());
        System.out.println(book1.getAuthor());

        System.out.println("Book age: "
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
    }
}
