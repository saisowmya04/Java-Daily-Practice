package Super;

public class ChildVariable extends ParentVariable {
	int y=20;
	
	public void child() {
		System.out.println("child variable: "+y);
		System.out.println("parent variable: "+super.x);
	}

	public static void main(String[] args) {
		ChildVariable c=new ChildVariable();
		c.child();
	}

}
