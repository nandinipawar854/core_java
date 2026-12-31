package prime;

public class first {

	public static void main(String[] args) {
		int sum=0;
		int number=2;
		int counter=0;
		
		while(counter<251) {
			boolean flag=false;
            for(int i=2;i<number;i++) {
            	if(number%i==0) {
            		flag=true;
            	}
            }
            if(flag==false) {
            	System.out.println("prime:"+number);
            	sum=sum+number;
            	counter++;
            }
            number++;
		}
		System.out.println("sum:"+sum);
		System.out.println("counter:"+counter);
	}



	}


