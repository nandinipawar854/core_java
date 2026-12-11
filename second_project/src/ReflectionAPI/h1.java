package ReflectionAPI;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
public class h1 {

	
public static void main(String[] args)throws ClassNotFoundException {
		
		Class <?>cls=Class.forName("ReflectionAPI.A");
		Field[] field=cls.getDeclaredFields();
		
		System.out.println(field.length);
		
		for(int i=0;i<field.length;i++) {
			System.out.println(field[i]);
		}
	}

}
class A{
	public int age;
	
	public String name;
	
	private String email;
}