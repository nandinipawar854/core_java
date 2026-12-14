package practise;

public class first100prime {

	public static void main(String[] args) {
		int num=2;
		int sum=0;
		int counter=0;
		
		while(counter<100) {
		boolean flag=true;
		for(int i=2;i<num;i++)
		{
			if(num%i==0) {
				flag=false;
				break;
			}
		}
		if(flag) {
			System.out.println("prime:"+num);
			counter++;
			sum=sum+num;
		}
		
		
		num++;
		}
		System.out.println(counter);
		System.out.println(sum);
	}
}

			
			
		