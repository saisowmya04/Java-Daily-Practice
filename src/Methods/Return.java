//Day 22 - Methods and its types, Return
package Methods;

public class Return {
	
	public int generateNumber() {
		return 100;
	}

	public static void main(String[] args) {
		Return r=new Return();
		int num=r.generateNumber();
		System.out.println(num);
	}

}
