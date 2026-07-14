package Constructors;

public class Student2 {

		int age;
		String name;
		
		//parameterised constructor
		public Student2(int sage, String sname) {
			age=sage;
			name=sname;
		}
		
		//copy constructor
		public Student2(Student2 s1) {
			age=s1.age;
			name=s1.name;
		}
		
		public void display() {
			System.out.println("age: "+age);
			System.out.println("name: "+name);
		}
		
	public static void main(String[] args) {
		Student2 s1=new Student2(22,"Sowmya");
		System.out.println("s1 object detials");
		s1.display();
		
		Student2 s2=new Student2(s1);
		System.out.println("s2 object details");
		s2.display();
		
		
		
		
	}

}
