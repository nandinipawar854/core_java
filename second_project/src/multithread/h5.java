package multithread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class h5 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// TODO Auto-generated method stub
         
		
		
		Callable<Integer>c1=()->{Thread.sleep(1000);
			return 10+20;};
			
			Callable<Integer>c2=()->{Thread.sleep(4000);
				return 30+20;};
				
				
				ExecutorService ex=Executors.newFixedThreadPool(2);
				System.out.println("getting the values:");
				Future<Integer>f=ex.submit(c1);
				Future<Integer>f2=ex.submit(c2);
				
				System.out.println(f.get());
				System.out.println(f2.get());
				
				ex.shutdown();
	}

}
