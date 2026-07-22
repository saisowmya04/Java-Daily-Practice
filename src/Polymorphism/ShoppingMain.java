//practice question - polymorphism(constructor overloading) - Online Shopping Product
package Polymorphism;

public class ShoppingMain {

	public static void main(String[] args) {
		Shopping s1=new Shopping("Kurtis");
		Shopping s2=new Shopping("Jeans",899);
		Shopping s3=new Shopping("Plazo",999,"Clothes");
		
		s1.display();
		System.out.println();
		s2.display();
		System.out.println();
		s3.display();
		
	}

}
