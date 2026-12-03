package oops_inhertitance;
	
	public class Manager extends Employee {
		String teamName;
		Manager(String name, int employeeId, double salary , String teamName){
			super (name,employeeId, salary);
			
			this.teamName = teamName;
			
		}
		
		void work() {
			System.out.println(name + "is managing the " + teamName + " team name" );
			
		}
		void conductMeeting() {
			System.out.println(name + " is conducting a meeting");
		}

	}


