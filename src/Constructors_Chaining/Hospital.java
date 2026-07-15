//Day 21: Constructor chaining and this keyword- Practice Problem
package Constructors_Chaining;

public class Hospital {
	int pid;
	String pname;
	String disease;
	double bill;
	
	public Hospital(int pid) {
		this.pid=pid;
		
	}
	
	public Hospital(int pid,String pname) {
		this.pid=pid;
		this.pname=pname;
		System.out.println("Patient Registration Started");
		System.out.println("Patient ID: "+pid);
		System.out.println("Patient Name: "+pname);
	}
	
	public Hospital(int pid,String pname,String disease){
		this(pid,pname);
		this.disease=disease;
		System.out.println("Disease: "+disease);
	}
	
	public Hospital(int pid,String pname,String disease,double bill) {
		this(pid,pname,disease);
		this.bill=bill;
		System.out.println("Bill Amount: "+bill);
		
	}

	public static void main(String[] args) {
		Hospital hos=new Hospital(101,"Rahul","Fever",2500.0);
		
	}

}
