package constructor;

public class defaultconst {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student_details s1=new Student_details();
		s1.display();
		System.out.println(s1.id);
		System.out.println(s1.name);
	}

}
class Student_details{
	
	int id;
	String name;
	
	void display() {
		System.out.println("this is display method");
//		System.out.println(id);
//		System.out.println(name);
	}


	}


