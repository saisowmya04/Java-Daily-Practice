//password length validation - exception handling
package Exceptions;

public class PasswordLengthValidation {

	static String s;
	
	static void password(String s) throws PassowrdLengthException {
		if(s.length()<=8) {
			throw new PassowrdLengthException("Password length should be 8 characters");
		}
		System.out.println("Password created succesfully");
	}
	public static void main(String[] args) {
		//password("Charan");
		/*
		 * try { password("charan"); }catch(PassowrdLengthException e) {
		 * System.out.println(e.getMessage());
		 * System.out.println("Password creation failed");
		 * System.out.println("Retry again"); }
		 */
		System.out.println("program completed");
		
	}

}
