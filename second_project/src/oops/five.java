package oops;

import java.util.function.Predicate;

public class five {

	public static void main(String[] args) {
		
		
		Predicate<Integer>Pred=(t)->{return t>5 && t<10;};

		System.out.println(Pred.test(20));
	}

}
