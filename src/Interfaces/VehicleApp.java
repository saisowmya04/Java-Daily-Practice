//Interfaces example - car
package Interfaces;

public class VehicleApp {

	public static void main(String[] args) {
		Car f1=new Forturer();
		Car s1=new Slavia();
		
		f1.turnDirection("right");
		
		f1.stop();
		System.out.println();
		s1.turnDirection("left");
		s1.accelerate(70);
		
	}

}
