//day -28 -Employee management system
//Concepts Covered
/*Hierarchical Inheritance
Constructor Chaining
Method Overriding
super Keyword
Encapsulation*/

package Super;

public class Tester extends Employee {
	private String testingtool;
	private String automationtype;
	
	//parameterized constructor
	public Tester(int empid, String empname, int salary, String testingtool, String automationtype) {
		super(empid,empname,salary);
		this.testingtool=testingtool;
		this.automationtype=automationtype;
	}
	
	//displaying details
	public void displayDetails() {
		
		super.displayDetails();
		
		System.out.println("Testing Tool            : "+testingtool);
		System.out.println("Automation Type         : "+automationtype);
	}
}
