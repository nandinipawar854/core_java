package oops;

public class third {

	public static void main(String[] args) {
	 
		I_dev<Integer, Integer ,Integer> dev=(t,a)->{return t+a;};
		System.out.println(dev.add(21, 22));
	}

}
 interface I_dev<T ,A ,R>{
	 
	R add(T t1,A a1);
 }
 
 
 