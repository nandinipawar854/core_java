package streamAPI;

public class fun3 {

	public static void main(String[] args) {
		function <String ,Integer> fun=(s)->{return s.length();};
		
		System.out.println(fun.apply("function inteface"));
	}

}
interface function<T,R>{
	R apply(T t);
}