//practice question - Student Admission System - polymorphism(constructor overloading)
package Polymorphism;

public class Student {
	
	String name;
	String course;
	double fee;
	
	//constructor-1
	public Student(String name) {
		this.name=name;
	}
	
	//constructor-2
	public Student(String name, String course) {
		this.name=name;
		this.course=course;
	}
	
	//constructor-3
	public Student(String name,String course,double fee) {
		this.name=name;
		this.course=course;
		this.fee=fee;
	}
	
	//constructor-4
	public void display() {
		System.out.println("Name: "+name);
		System.out.println("Course Enrolled: "+course);
		System.out.println("Course fee: "+fee);
	}
	
	

}
