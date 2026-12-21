package library;

public class Librarian {
    private String name;
    private int experience;
    private double salary;

    public Librarian(){
        this.name = "Unknown";
        this.experience = 0;
        this.salary = 0.0;
    }

    public Librarian(String name, int experience, double salary){
        this.name = name;
        this.experience = experience;
        this.salary = salary;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName() {
        return this.name;
    }

    public void setExperience(int experience){
        this.experience = experience;
    }
    public int getExperience(){
        return this.experience;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary!");
        }
    }
    public double getSalary() {
        return this.salary;
    }

    public double calculateAnnualSalary() {
        return this.salary * 12;
    }

    public void increaseSalary(double amount) {
        if (amount > 0) {
            this.salary += amount;
        } else {
            System.out.println("Invalid amount!");
        }
    }
}
