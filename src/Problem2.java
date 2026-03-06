public class Problem2 {

    public static void main(String[] args) {

        Manager manager = new Manager("Bobir", 101, 80000);
        Developer developer = new Developer("Alish", 102, 60000);
        Intern intern = new Intern("Mirma", 103, 20000);

        System.out.println("=== Employee Information ===");
        manager.displayInfo();
        developer.displayInfo();
        intern.displayInfo();

        System.out.println();

        manager.assignTask("Build Login System", developer);
        manager.approveLeave("Alish");

        System.out.println();

        developer.writeCode();
        developer.fixBug();

        System.out.println();

        intern.attendTraining();
        intern.submitReport();
    }
}