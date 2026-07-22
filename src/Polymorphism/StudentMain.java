//practice question - Student Admission System - polymorphism(constructor overloading)
package Polymorphism;

public class StudentMain {

	public static void main(String[] args) {
		Student s1=new Student("Sai");
		Student s2=new Student("Ravi","AIDS");
		Student s3=new Student("Sam","CSE",90000);
		
		s1.display();
		System.out.println();
		s2.display();
		System.out.println();
		s3.display();
		
	}

}
