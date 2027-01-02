package consumerinterface_streamapi;

import java.util.function.Consumer;

public class second {

	public static void main(String[] args) {
		
        Consumer<Integer> cons=(i)->{System.out.println(i+2);
	};
	
	 Consumer<Integer> cons3=cons.andThen((j)->{System.out.println(j*4);});
	 cons3.accept(100); 
	 
	 
}
}