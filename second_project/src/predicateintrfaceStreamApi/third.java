package predicateintrfaceStreamApi;

import java.util.function.Predicate;

public class third {

	public static void main(String[] args) {
		
//				And() method of the predicate.
				
				Predicate<Integer>pred=(t)->{return t>100;};
				 
				 Predicate <Integer>pred1=pred.and((t)->{
					 return t>1000;
				 });
				 System.out.println(pred1.test(1980));

			}

		
	}


