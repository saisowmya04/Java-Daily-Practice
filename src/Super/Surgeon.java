//day 28 - super class - practice question(hospital management system)
/*Concepts Covered:
	Single Inheritance
	Constructor Chaining (super())
	Method Overriding
	Encapsulation*/

package Super;

public class Surgeon extends Doctor{
	
		private String stype;
		private int exp;
		
		//parameterized constructor
		public Surgeon(int doctorid, String doctorname, String specialization, String stype,int exp) {
			super(doctorid,doctorname,specialization);
			this.stype=stype;
			this.exp=exp;
		}
		
		public void displayDetails() {
			super.displayDetails();
			System.out.println("Surgeon type: "+stype);
			System.out.println("Years of Experience: "+exp +" Years");
		}
	


}


