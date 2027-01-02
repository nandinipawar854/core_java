package predicateintrfaceStreamApi;

import java.util.function.Predicate;

public class second {

	public static void main(String[] args) {
		
		  
//			 negate() method of the predicate.
				
				 Predicate <Integer>pred=(t)->{return t>100;};
				 System.out.println(pred.test(11));
				 
				 Predicate<Integer>pred1=pred.negate();
				 System.out.println(pred1.test(5));
			}

		

	}


