package oops;

public class Throws {

	public static void main(String[] args) {
		visa v=new visa();
	
	
		try {
           v.apply();
		}
		catch(AException|BException ex) {
		}
		}
		
}
class visa{
	public void apply() throws AException,BException
	{
		int age=19;
		if(age<20)
		{
			throw new AException();
		}
		else if(age>20 && age<40)
		{
			throw new BException();
		}
	}
}
class AException extends Exception{
	
}
class BException extends Exception{
	
	

}




	


