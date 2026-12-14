package copying;

public class five {
//shallow copy
	public static void main(String[] args) throws CloneNotSupportedException {
		Actoress3 add1 = new Actoress3(
                "Shradha", "Nanded", "Maharashtra", "8856849107");

        Actor3 add = new Actor3("Vijay", 12.000, "good", add1);

        System.out.println("Original Actor: " + add.name);
        System.out.println("Original Actress city: " + add.add1.city);

        // Shallow Copy
        Actor3 add2 = (Actor3) add.clone();

        System.out.println("\nBefore changing:");

        System.out.println("add city: " + add.add1.city);
        System.out.println("add2 city: " + add2.add1.city);

        // Changing original actress city
        add.add1.city = "Mumbai";

        System.out.println("\nAfter changing:");

        System.out.println("add city: " + add.add1.city);
        System.out.println("add2 city: " + add2.add1.city);

        // Changing mobile
        add.add1.mobile = "1234567890";

        System.out.println("\nAfter changing mobile:");

        System.out.println("add mobile: " + add.add1.mobile);
        System.out.println("add2 mobile: " + add2.add1.mobile);
    }
}

class Actor3 implements Cloneable {

    String name;
    double salary;
    String performers;
    Actoress3 add1;

    public Actor3(String name, double salary,
                 String performers, Actoress3 add12) {

        this.name = name;
        this.salary = salary;
        this.performers = performers;
        this.add1 = add12;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

class Actoress3 implements Cloneable {

    String name;
    String city;
    String state;
    String mobile;

    public Actoress3(String name, String city,
                    String state, String mobile) {

        this.name = name;
        this.city = city;
        this.state = state;
        this.mobile = mobile;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

	}


