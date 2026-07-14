package Constructors;

public class Student1 {
	int age;
	String name;
	
	//parameterized constructor
	public Student1(int sage, String sname) {
		age=sage;
		name=sname;
	}
	
	public void display() {
		System.out.println("age: "+age);
		System.out.println("name: "+name);
	}

	public static void main(String[] args) {
		Student1 s1=new Student1(22,"Sowmya");
		System.out.println("s1 object details");
		s1.display();
		
		Student1 s2=new Student1(20,"Charan");
		System.out.println("s2 object details");
		s2.display();
		
	}

}
