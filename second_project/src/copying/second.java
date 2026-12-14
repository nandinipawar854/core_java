package copying;

public class second {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Actress ac=new Actress("Madhuri");
		
		Actress ac2=(Actress)ac.clone();
		ac2. name="katrina";
		
		System.out.println(ac.name);
		System.out.println(ac2.name);
	}

}
 class Actress implements Cloneable {
	 
	 String name;
	 public Actress(String name) {
		 System.out.println("***");
		 this.name=name;
	 }
	 public Object clone() throws CloneNotSupportedException {
		 return super.clone();
	 }
	
 }