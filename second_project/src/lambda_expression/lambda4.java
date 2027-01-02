package lambda_expression;



public class lambda4 {
	public static void main(String[] args) {
	I_gen<String,Integer>jung=(i,a)->{System.out.println(i.length()+a);
	};
	jung.display("pune",4);

	}
}
interface I_gen<T,A>
{
	void display(T i,A a);
}

