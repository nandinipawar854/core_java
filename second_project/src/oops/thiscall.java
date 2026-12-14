package oops;


public class thiscall {

	public static void main(String[] args) {
		Student stud=new Student();
		stud.display();
		
	}
}
class Student{
	 void Study(){
		System.out.println("Student is studying");
	}

  void display() {
	  this.Study();
	  {
		  System.out.println("method display");
	  }
  }


	}

   
