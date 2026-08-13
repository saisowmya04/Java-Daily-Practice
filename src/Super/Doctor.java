//day 28 - super class - practice question(hospital management system)
/*Concepts Covered:
	Single Inheritance
	Constructor Chaining (super())
	Method Overriding
	Encapsulation*/
package Super;

public class Doctor {

	private int doctorid;
	private String doctorname;
	private String specialization;
	
	public Doctor(int doctorid, String doctorname, String specialization) {
		this.doctorid=doctorid;
		this.doctorname=doctorname;
		this.specialization=specialization;
		
	}
	
	//getters to access private variables
	public int getDoctorId() {
		return doctorid;
	}
	
	//getters to access private variables
	public String getDoctorName() {
		return doctorname;
	}
	
	//getters to access private variables
	public String getSpecialization() {
		return specialization;
	}
	
	//setters to update values
	public void setDoctorId(int doctorid) {
		this.doctorid=doctorid;
	}
	
	//setters to update values
	public void setDoctorName(String doctorname) {
		this.doctorname=doctorname;
	}
	
	//setters to update values
	public void setSpecialization(String specialization) {
		this.specialization=specialization;
	}
	
	//to display all the details
	public void displayDetails() {
		System.out.println("Doctorid: "+doctorid);
		System.out.println("Doctor name: "+doctorname);
		System.out.println("Specialization: "+specialization);
	}
}
