package inheritance;
public class CompanyApp {
    public static void main(String[] args) {

        EmployeeExample emp1 = new Developer(101, "Jashuu", 40000);
        EmployeeExample emp2 = new Manager(102, "Revanth", 50000);

        emp1.displayDetails();
        emp1.calculateSalary();

        System.out.println("----------------");

        emp2.displayDetails();
        emp2.calculateSalary();
    }
}
