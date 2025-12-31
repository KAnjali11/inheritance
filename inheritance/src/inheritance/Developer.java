package inheritance;

public class Developer extends EmployeeExample {

    public Developer(int id, String name, double basicSalary) {
        super(id, name, basicSalary); // calling parent constructor
    }
    public void calculateSalary() {
        double totalSalary = basicSalary + 10000; // bonus
        System.out.println("Developer Salary: " + totalSalary);
    }
}
