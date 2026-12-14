package exceptionhandling;

public class exceptionprpogation {

	public static void main(String[] args) {
		try {
			String traffic_light="red";
			
			if(traffic_light.equals("red")) {
				throw new RedSignalException("red signal stop.");
			}
			else {
				System.out.println("please proceed!");
			}
		}catch(RedSignalException ex) {
				System.out.println(ex.getMessage());
				
				System.out.println("ent the program");
		
			}
		}
	}
	class RedSignalException extends Exception{
		public RedSignalException(String str) {
			super(str);
		}
	
	}


