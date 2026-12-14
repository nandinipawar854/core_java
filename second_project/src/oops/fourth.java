package oops;

public class fourth {

	public static void main(String[] args) {
		I_rim<Integer,Integer>ir=(i1,i2)->{return
	i1+i2;};
	System.out.println(ir.add(29, 30));
	
	

	}

}
 interface I_rim<T,R>{
	 R add(T t1,T t2);
 }