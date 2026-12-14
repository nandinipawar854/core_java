package oops;

public class second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  I_j i=(s1,s2)->{return s1.length()+s2.length();};
  
  System.out.println(i.demo("abcd", "ijkl"));
	
	}
}
interface I_j{
	int demo(String s1,String s2);
}
