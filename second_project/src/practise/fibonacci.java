package practise;

public class fibonacci {

	 public static void main(String[] args) {
		 int num=10;
		 int a=0;
		 int b=1;
		
	   System.out.println("fibonacci series");

	   for(int i=1;i<=num;i++) {
		System.out.print(a+" ");
			  
		  int c=a+b ;
		   a=b;
		   b=c; 
		   
		}
	}

}
