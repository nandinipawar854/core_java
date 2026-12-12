package collectionframeworks;

public class hashcodeusecustomclass {

	public static void main(String[] args) {
		Animal a1=new Animal(100,"tiger");
		Animal a2=new Animal(100,"tiger");
		
		System.out.println(a1.hashCode());
		System.out.println(a2.hashCode());
		System.out.println(a1.equals(a2));
	}

}
class Animal{
	int age;
	String name;
	
	public Animal(int age, String name) {
		this.age = age;
		this.name = name;
	}
	
	public int hashCode() {
		return this.age+this.name.length();
	}
	
	public boolean equals(Object obj) {
		Animal a=(Animal)obj;
		return this.age==a.age && this.name.equals(a.name);
	}
	
	


	}


