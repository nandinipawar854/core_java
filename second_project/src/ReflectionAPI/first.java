package ReflectionAPI;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
public class first {

	public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, SecurityException, InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException, NoSuchFieldException {
	
		 
		Class<?> cls=Class.forName("ReflectionAPI.library");
        Constructor<?>cons=cls.getDeclaredConstructor(int.class,String.class);
        
        cons.trySetAccessible();
        
        Object obj=cons.newInstance(123,"pune");
        
        
        
        Method m=cls.getDeclaredMethod("display",String.class);
        		m.trySetAccessible();
                m.invoke(obj,"latur");
                
                
                Field f=cls.getDeclaredField("district");
                f.trySetAccessible();
                System.out.println(f.get(obj));
                f.set(obj,"amravati");
                System.out.println(f.get(obj));
                
                
	}

}
class library{
	
	 private  String district="nagpur" ;
		 
	 
	private library (int i,String s) {
		System.out.println("*****************");
		System.out.println(i+s.length());
	}
		
		private void  display (String city) {
			System.out.println("welcome to latur:"+city);
		}
		
	}
	



	
	

  



