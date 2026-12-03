package oops_inhertitance;

public class Developer extends Employee  {
	
	String programmingLanguage;
	
	
	Developer(String name, int employeeId, double salary) {
		
		
		super(name, employeeId, salary);
		
		this.programmingLanguage = programmingLanguage;
		
		
		
	}
	
	void work () {
		System.out.println(name + " is developing software using  " + programmingLanguage );
		
		
	}
	
	void debugCode() {
		System.out.println(name + " is debugging code. ");
	}
	

}