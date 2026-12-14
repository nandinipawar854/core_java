package exceptionhandling;

public class customexception {
	public static void main(String[] args) {
		try {
			int age=20;

			if(age<=18) {
				throw new InvalidAgeException("your age is invalid");
			}
			else {
				System.out.println("please vote..");
			}
		
		}catch(InvalidAgeException ex) {
			ex.printStackTrace();
			System.out.println("end..");
		}
	}
}

class InvalidAgeException extends Exception{
	public InvalidAgeException(String str) {
		super(str);
	
}
}