public class Employee {

    protected String name;
    protected int ID;
    protected double salary;

    public Employee(String name, int employeeID, double salary) {
        this.name = name;
        this.ID = ID;
        this.salary = salary;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + ID);
        System.out.println("Salary: " + salary);
    }
}