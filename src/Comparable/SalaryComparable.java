//implementation of comparable and comparator in program
package Comparable;

import java.util.Comparator;

public class SalaryComparable implements Comparator<Employee> {

	@Override
	public int compare(Employee e1, Employee e2) {
		return Integer.compare((int)e1.salary, (int)e2.salary);
	}

}
