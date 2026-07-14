package Constructors;

public class Student {
	int age;
	String name;

	//default constructor
	public Student(){
		age=23;
		name="ram";
	}
	
	public void display() {
		System.out.println("age: "+age);
		System.out.println("name: "+name);
	}
	

	public static void main(String[] args) {
		Student s1=new Student();
		System.out.println("s1 object details");
		s1.display();
		
		Student s2=new Student();
		System.out.println("s2 object details");
		s2.display();
		
	}

}
