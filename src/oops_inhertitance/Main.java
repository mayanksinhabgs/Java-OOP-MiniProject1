package oops_inhertitance;



public class Main {
	
	public static void main (String [] args) {
		Developer d1 = new Developer ("Mayank " , 007, 60000);
		Manager m1 = new Manager ("Shiva ", 002,60000,"Backend ");
		
		System.out.println("===== DEVELOPER DETAILS =======");
		
		d1.displayDetails();
		d1.work();
		d1.debugCode();
		
		System.out.println("Annual Salary : " + d1.calculateAnnualSalary());
		
		System.out.println("====MANAGER DETAILS ======");
		m1.displayDetails();
		m1.work();
		m1.conductMeeting();
		
		System.out.println("Annual salary: "+ m1.calculateAnnualSalary());
		
	}

}
