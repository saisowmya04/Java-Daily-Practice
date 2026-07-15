//Practice Question - Parameterized Constructor
package Constructors;

public class Employee {

	int empid;
	String ename;
	String department;
	int salary;
	
	public Employee(int empid, String ename, String department, int salary) {
		this.empid=empid;
		this.ename=ename;
		this.department=department;
		this.salary=salary;
	}
	
	public void display() {
		System.out.println("Employee ID  : "+empid);
		System.out.println("Name         : "+ename);
		System.out.println("Department   : "+department);
		System.out.println("Salary       : "+salary);
		System.out.println();
	}
	
	public static void main(String args[]) {
		Employee emp1=new Employee(101,"Ravi","HR",35000);
		Employee emp2=new Employee(102,"Priya","Developer",55000);
		Employee emp3=new Employee(103,"Kiran","Testing",42000);
		
		emp1.display();
		emp2.display();
		emp3.display();
		
		
	}
}
