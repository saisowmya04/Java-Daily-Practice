//car rental system(car owner to customer) using customer by using scanner class 
package Encapsulation;

public class Car {
	private String model;
	private int year;
	
	//getters to access private variables
	public String getModel() {
		return model;
	}
	
	//getters to access private members
	public int getyear() {
		return year;
	}
	
	//setters to update values
	public void setModel(String model) {
		this.model=model;
	}
	
	//setters to update values
	public void setYear(int year) {
		this.year=year;
	}
}
