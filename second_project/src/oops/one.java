package oops;

import java.util.function.Predicate;

public class one {

	public static void main(String[] args) {
		
		Predicate<Integer>prod=(t)->{return t>10;};
		
		Predicate<Integer>prod2=prod.negate();
	
  System.out.println(prod.test(23));
  System.out.println(prod2.test(23));
	}

}
