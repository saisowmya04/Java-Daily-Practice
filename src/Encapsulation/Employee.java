//Day 25 - employee books cab(Encapsulation) program-1
package Encapsulation;

public class Employee {
	
	private int empid;
	private String empname;
	
	//getters to access private variables
	public int getEmpId() {
		return empid;
	}
	
	//getters to access private variables
	public String getEmpName() {
		return empname;
	}
	
	//setters to update values in datamembers(or)variables
	public void setEmpId(int empid) {
		if(empid>0) {
			this.empid=empid;
		}
		else {
			System.out.println("Invalid User Id");
		}
		
	}
	
	//setters to update values in datamembers(or)variables
	public void setEmpName(String empname) {
		this.empname=empname;
	}
	

}
