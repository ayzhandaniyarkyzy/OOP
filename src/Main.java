public class Main {
    public static void main(String[] args) {
        Book book1 = new Book();
        book1.name = "1984";
        book1.year = 1949;
        book1.author = "George Orwell";

        Book book2 = new Book();
        book2.setData("The Hobbit", 1937, "J.R.R. Tolkien");

        Book book3 = new Book(
                "Harry Potter",
                1997,
                "J.K. Rowling"
        );
        System.out.println("Book 1: " + book1.name + ", " + book1.year + ", " + book1.author);
        System.out.println("Book 2: " + book2.name + ", " + book2.year + ", " + book2.author);
        System.out.println("Book 3: " + book3.name + ", " + book3.year + ", " + book3.author);
    }
}
