package inheritance;

class Manager extends EmployeeExample {

    public Manager(int id, String name, double basicSalary) {
        super(id, name, basicSalary);
    }
    public void calculateSalary() {
        double totalSalary = basicSalary + 20000; // manager allowance
        System.out.println("Manager Salary: " + totalSalary);
    }
}
