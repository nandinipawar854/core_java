package multithread;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class h2 {

	public static void main(String[] args) {
		 Runnable run=()->{
			 System.out.println("heyy");};
		 Runnable run2=()->{
			 System.out.println("wish happy birthdayyy");};
		 
		 ScheduledExecutorService  ex=Executors.newSingleThreadScheduledExecutor();
		 
		 
		  ex.schedule(run,2,TimeUnit.SECONDS);
		  ex.schedule(run2,10,TimeUnit.SECONDS);
		 
		 ex.shutdown();
		 
	}

}
