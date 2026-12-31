package prime;

public class second {

	public static void main(String[] args) {
		int sum=0;
		int counter=0;
		
		for(int i=1;i<=100;i++) {
			if(i==1) {
				continue;
			}
		
		boolean flag=false;

		for(int j=2;j<i;j++) {
			if(i%j==0) {
				flag=true;
			}	
			}
		if(flag==false) {
			System.out.println("prime:"+i);
			sum=sum+i;
			counter++;
		}
		}
		System.out.println("sum:"+sum);
		System.out.println("counter:"+counter);
	}
	
	}


