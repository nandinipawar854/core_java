package multithread;

import java.awt.Toolkit;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class h9 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		ScheduledExecutorService ex=Executors.newScheduledThreadPool(2);
		ScheduledFuture<String> f=ex.schedule(()->{
		Toolkit.getDefaultToolkit().beep();
		return "happy birthday";},10, TimeUnit.SECONDS);
		
		System.out.println(f.get());
		
		ScheduledFuture<?>f2= ex.scheduleAtFixedRate(()->{
		Toolkit.getDefaultToolkit().beep();
		
		System.out.println("doctor's appointnent");},30, 5, TimeUnit.SECONDS);
		
        System.out.println(f2.get());
		ex.shutdown();
		
	}




	}


