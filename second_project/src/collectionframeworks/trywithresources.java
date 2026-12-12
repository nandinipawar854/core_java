package collectionframeworks;

public class trywithresources {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(ABCD ab=new ABCD()){
			System.out.println("*****");
		}
		catch(Exception ex) {
			ex.printStackTrace();
		}
		System.out.println("^^^^^^^^^^");
	}

}
class ABCD implements AutoCloseable{
	public void close() throws Exception{
		System.out.println("shut the resource off");
	}

	}


