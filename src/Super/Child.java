package Super;

public class Child extends Parent{
	
	public Child() {
		super();//calls parent class constructor
		System.out.println("I am child class constructor");
	}

	public static void main(String[] args) {
		Child c=new Child();
		
	}

}
