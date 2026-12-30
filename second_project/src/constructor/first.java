package constructor;

public class first {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student(101,"shradha");
		s1.run();
		System.out.println(s1.id);
		System.out.println(s1.name);
	}

}
class Student{
	int id;
	String name;
	
	public Student(int id,String name) {
		this.id=id;
		this.name=name;	
	}
	public void run() {
		System.out.println("this is run method");
	}
	


	}


