package lambda_expression;



public class lambda2 {

	public static void main(String[] args) {
		I_add a=(int i,int j)->{System.out.println(i-j);
		};
		a.sub(20,40);
		}
	}
	interface I_add{
		void sub(int i,int j);
	
	}


