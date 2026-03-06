public class Intern extends Employee {

    public Intern(String name, int employeeID, double salary) {
        super(name, employeeID, salary);
    }

    public void attendTraining() {
        System.out.println(name + " is attending training.");
    }

    public void submitReport() {
        System.out.println(name + " submitted the internship report.");
    }
}