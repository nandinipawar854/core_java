package streamAPI;
 import java.lang.reflect.Constructor;
public class constructormethid {

	public static void main(String[] args)throws ClassNotFoundException {
	
		
		Class <?> Cls=Class.forName("streamAPI.Employee");
		 
		Constructor<?>[]Constructor=cls.getDeclareConstructor();
		
		 for(int i=0;i<Constructor.length;i++) {
			 System.out.println(Constructor[i]);
		 } 
		 System.out.println(Constructor.length);
	}

}
 Class Employee{
	 
	 public Employee() {
	 
	 
	 }
	 
	 public Employee(int i) {
		 
	 }
	 
	 
	 private Employee (int i,int j) {
		 
		 
	 }
 }
 