package multithread;

import java.util.concurrent.Callable;

public class h3 {

	public static void main(String[] args) throws Exception {
		Callable<String> c=()->{return "hello";};
		
		 System.out.println(c.call());
		 
		 Runnable r=()->{System.out.println("hello");};
		 r.run();
		 Callable<Integer> c1=()->{return 10+10;};
          System.out.println(c1.call());
		 
		 Runnable r1=()->{System.out.println(10+10);};
		 r1.run();	  

	}

}
