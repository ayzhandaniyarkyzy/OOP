package library;

public class Book {
    private String name;
    private int year;
    private String author;
    private boolean available;

    private static int bookCount = 0;

    public Book() {
        this.name = "Unknown";
        this.year = 0;
        this.author = "Unknown";
        this.available = true;
        bookCount++;
    }
    public Book(String name, int year, String author, boolean available) {
        this.name = name;
        this.year = year;
        this.author = author;
        this.available = available;
        bookCount++;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
    public void setYear(int year) {
        if (year > 0) {
            this.year = year;
        } else {
            System.out.println("Invalid year!");
        }
    }
    public int getYear(){
        return this.year;
    }
    public void setAuthor(String author){
        this.author = author;
    }
    public String getAuthor(){
        return this.author;
    }
    public boolean getAvailable() {
        return this.available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
    public int calculateAge(int currentYear) {
        return currentYear - this.year;
    }

    public void borrowBook() {
        if (this.available == true) {
            this.available = false;
            System.out.println("library.Book borrowed successfully!");
        } else {
            System.out.println("library.Book is not available!");
        }
    }
    public static int getBookCount() {
        return bookCount;
    }

}
