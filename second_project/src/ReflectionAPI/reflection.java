package ReflectionAPI;

import java.lang.reflect.Constructor;

import java.lang.reflect.Method;


public class reflection {

	public static void main(String[] args)throws ClassNotFoundException {
		Class <?> Cls=Class.forName("ReflectionAPI.student");
       // Method[]methods=Cls.getDeclaredMethods();
		Method[]methods=Cls.getMethods();
		 for(int i=0;i<methods.length;i++) {
			 System.out.println(methods[i]);
		 } 
		 
	}

}
 class student{
	 
	 public  void run() {
	 
		 System.out.println("*");
	 
	 }
	 
	 public  void display (String s) {
		 System.out.println(s);
	 }

	 
	 private int add (int i,int j) {
		return i+j;
	 }
		 
		 
	 }
 
 
	


