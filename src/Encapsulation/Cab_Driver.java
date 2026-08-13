//day 25 employee book cab(encapsulation) program1
//to get user details like empname and empid to cardriver, so we have used getters and setters in employee class
package Encapsulation;

public class Cab_Driver {

	public static void main(String[] args) {
		Employee e1=new Employee();
		e1.setEmpId(101);
		e1.setEmpName("Sai");
		System.out.println("Employee Id: "+e1.getEmpId());
		System.out.println("Employee Name: "+e1.getEmpName());
		//we can update values by using same object
		e1.setEmpId(102);
		e1.setEmpName("Sowmya");
		System.out.println("Employee ID: "+e1.getEmpId());
		System.out.println("Emp Name: "+e1.getEmpName());
		// we can update values by using different object also
		Employee e2=new Employee();
		e2.setEmpId(103);
		e2.setEmpName("Charan");
		System.out.println("Employee ID: "+e2.getEmpId());
		System.out.println("emplyee Name: "+e2.getEmpName());
	}

}
