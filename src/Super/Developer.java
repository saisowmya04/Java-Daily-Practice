//day -28 -Employee management system
//Concepts Covered
/*Hierarchical Inheritance
Constructor Chaining
Method Overriding
super Keyword
Encapsulation*/

package Super;

public class Developer extends Employee {
	private String language;
	private String name;
	
	//parameterized constructor
	public Developer(int empid, String empname, int salary, String language, String name) {
		super(empid,empname,salary);
		this.language=language;
		this.name=name;
	}
	
	

	//displaying the details
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Programming Language    : "+language);
		System.out.println("Project Name            : "+name);
		
	}
}
