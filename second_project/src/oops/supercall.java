package oops;

public class supercall {

	public static void main(String[] args) {
		 student2 std =new student2();
		  std.display();
	}
}
 class student1{
	 void study() {
		 System.out.println("student id studying");
	 }
 }
  class student2 extends student1{
  
  void display(){
	  super.study();{
		  System.out.println("method display");
	  }
		  
	  }
	  
  }
