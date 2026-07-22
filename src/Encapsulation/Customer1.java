//day 25 car rental system using encapsulation(by using scanner class)
package Encapsulation;

import java.util.*;
public class Customer1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		Car c1=new Car();
		String model1=sc.next();
		int year1=sc.nextInt();
		c1.setModel(model1);
		c1.setYear(year1);
		System.out.println("Model: "+c1.getModel());
		System.out.println("Year: "+c1.getyear());
	}

}
