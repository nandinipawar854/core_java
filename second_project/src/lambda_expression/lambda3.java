package lambda_expression;


public class lambda3 {

	public static void main(String[] args) {
		I_jungle<String> jung=(i,j)->{System.out.println(i.toUpperCase()+":"+j.toUpperCase());
		};
	     jung.display("abcd","ijkl");
	     
	     I_jungle<Integer>jung2=(i,j)->{System.out.println(i+j);
	     }; 
	     jung2.display(20,30);
	     
	     }
	}
	interface I_jungle<T>{
		void display(T i,T j);
	

	}


