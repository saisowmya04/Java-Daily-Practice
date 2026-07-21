//day 25 car rental system using encapsulation
package Encapsulation;


public class Customer1 {

	public static void main(String[] args) {
		Car c1=new Car();
		c1.setModel("Camry");
		c1.setYear(2020);
		System.out.println("Model: "+c1.getModel());
		System.out.println("Year: "+c1.getyear());
	}

}
