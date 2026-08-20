//implementation of comparable and comparator in program
package Comparable;

public class Employee implements Comparable<Employee> {
	int eid;
	String ename;
	double salary;
	
	//constructor
	public Employee(int eid, String ename, double salary) {
		
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
	}
	
	public String toString() {
		return "[id: "+eid+", name: "+ename+", salary: "+salary+"]";
	}

	@Override
	public int compareTo(Employee e1) {
		return this.eid-e1.eid;
	}
	
	
	

}
