package constructor;

public class parametreized {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student_info s1=new Student_info();
		s1.show();
		s1.id=101;
		s1.name="shradha";
	    System.out.println(s1.id);
	    System.out.println(s1.name);
	}

}
class Student_info{
	int id;
	String name;
	
	public void Student() {
		 
	}
	public void show() {
		
		System.out.println("this is show method");
	}

	}


