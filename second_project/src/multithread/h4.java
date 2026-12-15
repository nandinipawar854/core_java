package multithread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class h4 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		 Callable<String> ca=()->{return "pune";};
		
		ExecutorService ex=Executors.newSingleThreadExecutor();
		
		Future<String>f=ex.submit(ca);
		System.out.println(f.get());
		
		ex.shutdown();
	}

}
