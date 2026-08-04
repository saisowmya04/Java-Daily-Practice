//counting j and J in given string
package Strings;

public class Program1 {
	
	String s;
	//method
	int count=0;
	public void countJ(String s) {
		s=s.toUpperCase();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);//for getting character from each index
			if(ch=='J') {
				count++;
			}
		}
		System.out.println(count);
	}

	public static void main(String[] args) {
		Program1 p=new Program1();//if we want to call instance method(countJ method) in static method(main method) we need to create object 
		p.countJ("Javajava");
	}

}
