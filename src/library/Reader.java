package library;

public class Reader {
    private String name;
    private int age;
    private int booksBorrowed;

    public Reader() {
        this.name = "Unknown";
        this.age = 18;
        this.booksBorrowed = 0;
    }

    public Reader(String name, int age, int booksBorrowed) {
        this.name = name;
        this.age = age;
        setBooksBorrowed(booksBorrowed);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public void setBooksBorrowed(int booksBorrowed) {
        if (booksBorrowed >= 0 && booksBorrowed <= 3) {
            this.booksBorrowed = booksBorrowed;
        } else {
            System.out.println("Invalid number of books!");
        }
    }

    public int getBooksBorrowed() {
        return this.booksBorrowed;
    }

    public boolean canBorrow() {
        return this.booksBorrowed < 3;
    }

    public void borrowBook() {
        if (canBorrow()) {
            this.booksBorrowed++;
            System.out.println("library.Reader borrowed a book!");
        } else {
            System.out.println("library.Book limit reached!");
        }
    }
}
