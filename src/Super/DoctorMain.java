//day 28 - super class - practice question(hospital management system)
/*Concepts Covered:
	Single Inheritance
	Constructor Chaining (super())
	Method Overriding
	Encapsulation*/
package Super;
public class DoctorMain {

	public static void main(String[] args) {
		Surgeon s=new Surgeon(100,"Sowmya","General","Cardiologist",12);
		s.displayDetails();
		
	}

}
