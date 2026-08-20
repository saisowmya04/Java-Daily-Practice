//Interfaces example car
package Interfaces;

public class Forturer implements Car{

	@Override
	public void turnDirection(String dir) {
		if(dir.equals("Right") || dir.equals("right")) {
			System.out.println("Forturer car is turning right");
		}
		if(dir.equals("Left") || dir.equals("left")) {
			System.out.println("Forturer is turing left");
		}
	}

	@Override
	public void accelerate(int points) {
		if(points>10 && points<100) {
			System.out.println("Forturer is moving with speed of "+points);
		}
	}

	@Override
	public void stop() {
		System.out.println("Forturer has stopped");
	}
	
}
