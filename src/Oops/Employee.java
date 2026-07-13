package Oops;

public class Employee {

	
		int id;
		String ename;
		static String company="ABC";
		
		static {
			System.out.println("Static block1");
			
		}
		
		//instance block
		
		{
			System.out.println("Instance Block1");
		}
		
		public static void main(String args[]) {
			
			Employee e1=new Employee();
			e1.id=101;
			e1.ename="Sai";
			System.out.println(e1.id+" "+e1.ename+" "+company);
			
			Employee e2=new Employee();
			e2.id=102;
			e2.ename="Sowmya";
			System.out.println(e2.id+" "+e2.ename+" "+company);
			
		}
	

}
