//day -28 -Employee management system
//Concepts Covered
/*Hierarchical Inheritance
Constructor Chaining
Method Overriding
super Keyword
Encapsulation*/

package Super;

public class Employee {
	
	private int empid;
	private String empname;
	private int salary;
	
	//parameterized constructor
	public Employee(int empid, String empname, int salary) {
		this.empid=empid;
		this.empname=empname;
		this.salary=salary;
	}

	//getter of empid
	public int getEmpid() {
		return empid;
	}

	//setter of empid
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	
	//getter of empname
	public String getEmpname() {
		return empname;
	}
	
	//setter of empname
	public void setEmpname(String empname) {
		this.empname = empname;
	}
	
	//getter of salary
	public double getSalary() {
		return salary;
	}

	//setter of salary
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	//displaying details
	public void displayDetails() {
		
		System.out.println("Employee ID             : "+empid);
		System.out.println("Employee Name           : "+empname);
		System.out.println("Salary                  : "+salary);
		
	}
	
	
	

}
