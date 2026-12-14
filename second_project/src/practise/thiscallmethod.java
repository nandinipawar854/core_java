package practise;

public class thiscallmethod {

	public static void main(String[] args) {
		Student s=new Student();
		s.display();
	}
}
class Student{
	void student() {
		System.out.println("student is studying");
		
	}
  void display() {
	 this.student();
	 System.out.println("display method");
 }
 }