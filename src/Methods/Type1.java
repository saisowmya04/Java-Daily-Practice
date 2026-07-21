//Day 22 - Methods and its types, Return
//types of user defined methods - no return type and no parameter
package Methods;

public class Type1 {
	
	//no return type no parameter - instance methods(non static keyword)
	public void display() {
		System.out.println("Welcome Codegnan!");
	}
	
	
	//static method
	public static void display1() {
		System.out.println("All the best for all the students");
	}
	
	

	public static void main(String[] args) {
		Type1 t1=new Type1();
		t1.display();
		display1();
				
	}

}
