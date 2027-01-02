package predicateintrfaceStreamApi;

import java.util.function.Predicate;

public class first {

	public static void main(String[] args) {
		
			
				
//				test() method of the predicate

				Predicate<Integer>pred=(t)->{return t>10;};
				
				System.out.println(pred.test(15));
			}

		
	}


