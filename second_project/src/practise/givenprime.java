package practise;

public class givenprime {

	public static void main(String[] args) {
		int num=7;
		boolean flag=false;
		
		 for (int i=2;i<num;i++) {
			
			 if(num%i==0) {
				 flag=true;
				 break;
				 
			 }
			
		 }
			 if(flag==false)
			 {
				 System.out.println("prime");
			 }
			 else {
			 System.out.println("non prime");
		 }
			 
		 }
}



		