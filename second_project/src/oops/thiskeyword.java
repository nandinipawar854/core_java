package oops;


public class thiskeyword {

	public static void main(String[] args) {
		Student s=new Student(21);
		s.display();
		
	}
}
 class Student{
	 int age ;
	 
	 Student(int age){
		 this.age=age;
	 }
	 void display() {
		 System.out.println("age="+this.age);
		 
		 
		 
	 }
 }
