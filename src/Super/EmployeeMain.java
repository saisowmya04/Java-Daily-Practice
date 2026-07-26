//day -28 -Employee management system
//Concepts Covered
/*Hierarchical Inheritance
Constructor Chaining
Method Overriding
super Keyword
Encapsulation*/

package Super;

public class EmployeeMain {

	public static void main(String[] args) {
		Developer d=new Developer(201,"Anjali",65000,"Java","Online Banking System");
		
		Tester t=new Tester(202,"Kiran",55000,"Selenium","Hybrid Framework");
		
		System.out.println("----- Developer Details -----");
		d.displayDetails();
		
		System.out.println();
		
		System.out.println("----- Tester Details -----");
		t.displayDetails();
		 
	}

}
