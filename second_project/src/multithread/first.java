package multithread;
import java.util.ArrayList;
public class first {

	public static void main(String[] args) {
		 ShareResource sr=new ShareResource();
		 
		 Thread pt=new Thread(()->{
			 while(true) {
				
				 try {
				 sr.producer();
			 }catch(InterruptedException e) {
				 e.printStackTrace();
			 }
		 try {
			 Thread.sleep(1000);
		 }catch(InterruptedException e) {
			 e.printStackTrace();
		 
		 }
	}

});
		 Thread ct=new Thread(()->{
			 while(true) {
				
				 try {
				 sr.consumer();
			 }catch(InterruptedException e) {
				 e.printStackTrace();
			 }
		 try {
			 Thread.sleep(1000);
		 }catch(InterruptedException e) {
			 e.printStackTrace();
		 }
			 }
		 });
		 pt.start();
		 ct.start();
	}
}
		 
class ShareResource{ 
	 ArrayList<Integer> arr=new ArrayList<Integer>();
	 int counter=1;
	 
	 public synchronized void producer() throws InterruptedException {
	 while(arr.size()>=10) {
		 System.out.println("memory full");
		 wait();
	 }
	 System.out.println("producing element");
	  
	 arr.add(counter);
	  counter++;
	  System.out.println("notifying consumer");
	  notify();
	 }
	 public synchronized void consumer() throws InterruptedException
	 {
		 while(arr.isEmpty())
		 {
			 System.out.println("ababa..kuch nhi..remove krne ke liye");
			 wait();
		 }
	 System.out.println("removing elements...");
	 
	 System.out.println(arr.remove(0));
	 System.out.println("notifying producer");
	 notify();
	 }
}

	  
	 
	 
