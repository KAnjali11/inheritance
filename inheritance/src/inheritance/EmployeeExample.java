package inheritance;

public class EmployeeExample {
      int id;
      String name;
      double basicSalary;
      public EmployeeExample(int id,String name,double basicSalary) {
    	  this.id=id;
    	  this.name=name;
    	  this.basicSalary=basicSalary;
      }
      public void calculateSalary() {
    	  System.out.println("Basic Salary"+basicSalary);
      }
      public void displayDetails() {
    	  System.out.println("id:"+id);
    	  System.out.println("Name:"+name);
      }
}
