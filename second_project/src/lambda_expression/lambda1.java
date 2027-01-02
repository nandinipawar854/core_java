package lambda_expression;

public class lambda1 {

	public static void main(String[] args) {
		I_walk w=( i, j)->{
			System.out.println(i+j);
			
			};
			w.run(10,20);
			}

		}
		 interface I_walk{

			void run(int i,int j);
			
		
	}


