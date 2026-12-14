package oops;

public class firstclass {

	public static void main(String[] args) {
	
		I_animal animal=new I_animal(){
			public void eat()
			{
				System.out.println("vegeterian");
			}
			public void run()
			{
				System.out.println("runs fast");
			}
			public int maxspeed() {
				return 300;
			}
		};
		
		
		animal.eat();
		animal.run();
		System.out.println(animal.maxspeed());
		
	}
}
interface I_animal{
	
	void eat();
	void run();
	int maxspeed();
}
