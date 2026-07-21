//Day 22 - Methods and its types, Return
package Methods;

public class Type2 {
	
	public void display() {
		System.out.println("Welcome Codegnan");
		display1();
	}
	
	public static void display1() {
		System.out.println("All the best for students");
	}

	public static void main(String[] args) {
		Type2 t2=new Type2();
		display1();
		t2.display();
		display1();
		
	}

}
