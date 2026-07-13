package conditional;

public class continue_skip {

	public static void main(String[] args) {
		int n=1;
		
		while(n<=50) {
			
			if(n%5==0) {
				
				n+=1;
				continue;
			}
			System.out.println(n);
			n++;
		}

	}

}
