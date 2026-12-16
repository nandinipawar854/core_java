package list_interface;
import java.util.List;
import java.util.ArrayList;

public class First {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer>arr=new ArrayList<>();
		
		arr.add(10);
		arr.add(20);
		arr.add(30);
		arr.add(5);
		arr.add(90);
		arr.add(74);
		
		System.out.println(arr);
		System.out.println(arr.size());
		
		System.out.println(arr.get(1));
		System.out.println(arr.remove(3));
		
		System.out.println(arr.contains(90));
		System.out.println(arr.isEmpty());
	}

}
