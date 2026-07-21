//Day 22 - Methods and its types, Return
//type -3 in methods == no return type with parameters
package Methods;

public class Type3 {
	
	//no return type with parameters
	public void add(int a, int b) {
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		Type3 t3=new Type3();
		t3.add(10,20);
	}

}
