package Arrays;

public class Practice5 {

	public static void main(String[] args) {
		int arr[]= {2,5,6,7,4,1};
		int target=5;
		
		for(int i=0;i<arr.length;i++) {
			for(int j=1;j<arr.length;j++) {
				if((arr[i]+arr[j])!=target) {
					continue;
				}
				System.out.println("The pair of elements are: "+arr[i]+" "+arr[j]);
			}
		}
	}

}
