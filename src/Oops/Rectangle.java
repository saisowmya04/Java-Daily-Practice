package Oops;

public class Rectangle {
	double length;
	double breadth;
	public static void main(String[] args) {
		
		Rectangle rect1=new Rectangle();
		rect1.length=20;
		rect1.breadth=30;
		
		Rectangle rect2=new Rectangle();
		rect2.length=30;
		rect2.breadth=40;
		
		System.out.println(rect1);
		System.out.println(rect2);
		System.out.println(rect1.length);
		System.out.println(rect1.breadth);
		System.out.println(rect2.length);
		System.out.println(rect2.breadth);
	}

}
