package Super;

public class ChildMethod extends ParentMethod {
	
	public void child() {
		super.parent();
		System.out.println("I am child class method");
	}

	public static void main(String[] args) {
		ChildMethod c=new ChildMethod();
		c.child();
	}

}
