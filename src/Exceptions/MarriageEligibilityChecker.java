package Exceptions;

public class MarriageEligibilityChecker {
	
	public void checkEligibility(int age) throws TooYoungException,TooOldException {
		if(age<18) {
			throw new TooYoungException("Marriage cannot be approved below 18 years");
		}
		else if(age>60) {
			throw new TooOldException("Marriage cannot be approved for above 60 years");
		}
		else {
			System.out.println("Marriage can be approved");
		}
	}
	
	public static void main(String args[]) {
		MarriageEligibilityChecker ch=new MarriageEligibilityChecker();
		try {
			//ch.checkEligibility(17);
			//ch.checkEligibility(23);
			ch.checkEligibility(65);
		}
		catch(TooYoungException e) {
			System.out.println(e.getMessage());
		}
		catch(TooOldException e) {
			System.out.println(e.getMessage());
		}
	}

}
