package prime;

public class third {

	public static void main(String[] args) {
		int sum=0;
		int counter=0;
		boolean flag=false;
		
		for(int i=1;i<=100;i++) {
			if(i%2==0) {
				System.out.println("even number:"+i);
				sum=sum+i;
				counter++;
			}
		}
		System.out.println("sum:"+sum);
		System.out.println("counter:"+counter);
		
		for(int i=2;i<sum;i++) {
			if(sum%i==0) {
				flag=true;
			}
		}
		if(flag==false) {
			System.out.println("prime:"+sum);
		}
		else {
			System.out.println("not prime:"+sum);
		}
	}



	}


