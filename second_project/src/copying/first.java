package copying;

public class first {

	public static void main(String[] args) {
		Student stud=new Student(100,"ashwini");
		 
		Student stud2=stud;
		
		stud2.name="nandini";
		System.out.println(stud.name);
           System.out.println(stud2.name);
	}

}
  class Student{
	  int id;
	  String name;
  
	  public Student(int id,String name) {
		  this.id=id;
		  this.name=name;
	  }
  }
  