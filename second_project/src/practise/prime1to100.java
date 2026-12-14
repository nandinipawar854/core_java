package practise;

public class prime1to100 {

	public static void main(String[] args) {
	
	    
		int sum=0;
		int counter=0;
		
		for(int i=1;i<100;i++) {
			boolean flag=false;
			
			for(int j=2;j<i;j++)
			{
				if(i%j==0) {
					flag=true;
					break;	
				}
			}
			if(flag==false)
			{
				System.out.println("prime:"+i);
				counter++;
				sum=sum+i;
			}
		}
		System.out.println(sum);
		System.out.println(counter);
	}
}

		