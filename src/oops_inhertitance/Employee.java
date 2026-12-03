package oops_inhertitance;

public class Employee {
	
		protected String name;
		protected int employeeId;
		protected double salary;
		
//		parent constructor
		
		Employee (String name, int employeeId, double salary ) {
			this.name = name;
			this.employeeId = employeeId;
			this.salary = salary;
			
		}
		void work() {
			System.out.println(name + " is working. ");
			
		}
		
		double  calculateAnnualSalary() {
			return salary * 12;
			
		}
		
		void displayDetails() {
			System.out.println("Name : " + name);
			System.out.println("Employee ID: " + employeeId);
			System.out.println("monthly Salary : " + salary);
		}
		

	}



