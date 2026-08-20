//Interface example car
package Interfaces;

public class Slavia implements Car{

	@Override
	public void turnDirection(String dir) {
		if(dir.equals("Right") || dir.equals("right")){
			System.out.println("Slavia car is moving right");
		}
		if(dir.equals("Left") || dir.equals("left")) {
			System.out.println("Slavia car is moving left");
		}
	}

	@Override
	public void accelerate(int points) {
		if(points>10 && points<100) {
			System.out.println("Slavia car is moving with speed of "+points);
		}
	}

	@Override
	public void stop() {
		System.out.println("Slavia car is stopped");
	}
	

}
