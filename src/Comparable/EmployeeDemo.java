//implementation of comparable and comparator in program
package Comparable;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class EmployeeDemo {
	public static void main(String[] args) {
		List<Employee> elist=new ArrayList<>();
		Employee e1=new Employee(1001,"Sam",67000.89);
		//to add elements into list
		elist.add(e1);
		elist.add(new Employee(1030,"Ram",78000.14));
		elist.add(new Employee(1006,"Rani",90000.75));
		//System.out.println(elist);
		System.out.println("before sorting");
		System.out.println(elist);
		System.out.println();
		System.out.println("after sorting based on id");
		Collections.sort(elist);
		System.out.println(elist);
		//to print line by line
		System.out.println();
		System.out.println("Sorting using salary");
		Collections.sort(elist,new SalaryComparable());
		System.out.println(elist);
		System.out.println();
		for(Employee e:elist) {
			System.out.println("Traversing each object in array");
			System.out.println(e);
			
			
			
			
		}
		
	}

}
