package streamAPI;

import java.util.Optional;

public class optional1 {
    
	public static void main(String[] args) {
		//Optional<String> ops=Optional.ofNullable(null);
		
       //System.out.println(ops.filter((i)->{return i.length()>5;}));
		
		
		//System.out.println(ops.orElse("mumbai"));
		
		//System.out.println(ops.orElseGet(()->{return new String("mumbai");}));
		
	//optional<Integer> Ops=Optional.ofNullable(null);
		
	//ystem.out.println(Ops.orElse(10));
	
		//Optional<Integer>ops=Optional.ofNullable(0);
		
	     //  System.out.println(ops.filter((i)->{return i>5;}));
			
	//	Optional<Integer>ops=Optional.ofNullable(null);
		//System.out.println(ops.orElseGet(()->{return (10);}));
		
		//Optional<Integer>ops=Optional.ofNullable(340);
	//System.out.println(ops.flatMap((i)->{return Optional.of(i);}));
		
		//Optional<String>ops=Optional.ofNullable("nandini"); 
		
		//String s=ops.orElseThrow(()->{return new DemoException();});
		
		// System.out.println(s);
	
	

 //class DemoException extends RuntimeException




   Optional<Integer> ops= List.of(11.13,12,16,18,21)

 .stream()
 .min((i,j))->{return Integer.compare(i, j);});
  
    System.out.println(ops.get());
	}
	
	}
	
	
    


