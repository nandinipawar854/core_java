package multithread;

public class h8 {

	public static void main(String[] args) {
	System.out.println("demo");	
  SharedResource sr= new SharedResource();
  
      Thread t1=new Thread(()->{
    	  sr.rearder();
    	  
      });
      Thread t2=new Thread(()->{
    	  try {
    		  Thread .sleep(2000);
    	  } catch(InterruptedException e) {
    		  e.printStackTrace();
    	  
    	  }
    	  sr.writer();
      });
      t1.start();
      t2.start();
  
	}

}
class SharedResource
{
	volatile boolean flag=true;
	
	public void rearder()
	{
		while(flag) {
			
		}
		System.out.println("reader stopped");
	}
	public void writer()
	{
		flag=false;
	}
}