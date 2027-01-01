package abstractt;

public class first {

	public static void main(String[] args) {
		

			

				Animal a=new Dog();
				a.eat();
				a.sleep();
			}

		}
		abstract class Animal{
			 public abstract void eat();
			 public abstract void sleep();
			
		}
		class Dog extends Animal{
			public void eat() {
				System.out.println("dog is eating.. ");
			}
			public void sleep() {
				System.out.println("dog is sleeping..");
			}
		
	}


