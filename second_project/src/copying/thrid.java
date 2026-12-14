package copying;

public class thrid {
// shallow copy
	public static void main(String[] args) throws CloneNotSupportedException {
		
        Actress add=new Actress("pune","maharastr","4130","karve road","7378961274");
        Employee em=new Employee (101,"nandini",add);
		 System.out.println(em.add.city);
		 System.out.println( add.pincode);
		 
		 System.out.println("em:"+em.name);
		 System.out.println("em pincode"+em.add.pincode);
		 
		  employee em2=(employee)em.clone();
		  
		 System.out.println("--------------------");
		 
		 System.out.println("em2:em.name");
		 System.out.println("em2 pincode"+em2.add.pincode);
		 
		 System.out.println("----------------------");
		 System.out.println("changing name of employee two:");
		 em2.name="ashwini";
		 
		 System.out.println("em:"+em.name);
		 System.out.println("em2:"+em2.name);
		 System.out.println("changing the pincode of the em2::");
		 em2.add.pincode="00000";
		 System.out.println("em name:"+em.add.pincode);
		 System.out.println("em2 name:"+em.add.pincode);
	}

}
 class Employee implements Cloneable{
	 int id;
	  String name;
	  Address add;
	public Employee(int id, String name, Address add) {
		super();
		this.id = id;
		this.name = name;
		this.add = add;
	}
	 public Object clone() throws CloneNotSupportedException {
		  return super.clone();
	 }
	
	 }
 
  class Address implements Cloneable{
	   String city;
	   String state;
	   String pincode;
	   String locality;
	   String mobile;
	public Address(String city, String state, String pincode, String locality, String mobile) {
		
		
		super();
		this.city = city;
		this.state = state;
		this.pincode = pincode;
		this.locality = locality;
		this.mobile = mobile;
	}
	 public Object clone() throws CloneNotSupportedException {
		  return super.clone();
	 }
  }