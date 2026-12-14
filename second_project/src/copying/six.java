package copying;
import java.lang.ref.Cleaner.Cleanable;
public class six {
  //shallow copy
	public static void main(String[] args) throws CloneNotSupportedException {
		
				
				Actoress add1 = new Actoress("Shradha","Nanded","Maharastra","8856849107");
				Actor add = new Actor("Vijay",12.000,"good",add1);
				
				System.out.println(add.name);


		        Actor add2 = (Actor) add.clone();
		        Actoress add3 = (Actoress) add1.clone();

		        System.out.println(add2.name);
		        System.out.println(add3.name);
		        
		       
				

			}

		}
			class Actor implements Cloneable{
				String name;
				double salary;
				String performers;
				Actoress add1;
				
				public Actor(String name, double salary, String performers, Actoress add1) {
					super();
					this.name = name;
					this.salary = salary;
					this.performers = performers;
					this.add1=add1;
				}
				
				public Object clone() throws CloneNotSupportedException {
					return super.clone();
				}
				
			}
			
			class Actoress implements Cloneable{
				String name;
				String city;
				String state;
				String mobile;
				public Actoress(String name, String city, String state, String mobile) {
					super();
					this.name = name;
					this.city = city;
					this.state = state;
					this.mobile = mobile;
				}
				
				public Object clone() throws CloneNotSupportedException {
					return super.clone();
				}

			
				
				
	}


