package Oops;

public class Student {
	int id;
	String name;
	static String instituteName;
	
	static {
		System.out.println("Static block1");
	}
	
	
	//instance block
	{
		System.out.println("Instance block1");
	}
	
	
	
	public static void main(String[] args) {
		
		Student stu1=new Student();
		stu1.id=101;
		stu1.name="Sai";
		
		Student stu2=new Student();
		stu2.id=102;
		stu2.name="Charan";
		
		Student stu3=new Student();
		stu3.id=103;
		stu3.name="Sowmya";
		
		System.out.println(stu1);
		System.out.println(stu2);
		System.out.println(stu3);
		System.out.println(stu1.id+" "+stu1.name);
		System.out.println(stu2.id+" "+stu2.name);
		System.out.println(stu3.id+" "+stu3.name);
		

	}

}

//if there is same name we use static keyword
//example for the above statement is there are 100 students in a class but they are studying in the same institute.so for that case we use "static String instituteName="Codegnan" , instead of writing codegnan for every student.it will print codegnan for every student instead of writing manually for every student

