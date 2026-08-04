//find the maximum difference between 2 elements
package Arrays;

public class Practice1 {

	public static void main(String[] args) {
		int arr[]={2,3,5,10,0,1};
        int max=0;
        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length;j++){
                
                int maxd=arr[j]-arr[i];
                if(maxd>max){
                    max=maxd;
                }
            }
        }
        System.out.println("The maximum difference: "+max);
	}

}


    