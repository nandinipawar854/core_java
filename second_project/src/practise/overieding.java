package practise;

public class overieding {

	public static void main(String[] args) {
		
	Father father=new Son();
	
		father.farming();
		
		father.irrigation();
		
		
	}
	
}
		
		
		
class Father{
	public void farming(){
		System.out.println("traditional farming");
		
	}
	 public void irrigation() {
		System.out.println("traditional approch");
		
	 }
		
	}
 class Son extends Father
 {
	 public void farming() {
		 System.out.println("mechanisation::tractors");
	 }
		 
 }
	


	
 

		
		
		
		
		
		
		
		
		
