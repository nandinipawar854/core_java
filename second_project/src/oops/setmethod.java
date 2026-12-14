package oops;
import java.util.List;
import java.util.HashSet;

public class setmethod {

	public static void main(String[] args) {
	 List<Integer>list=List.of(23,33,44,55,66,77,88,28,37);
	 
	 System.out.println(list);
	 
	 HashSet<Integer>set=new HashSet<Integer>();
	 
	 set.addAll(list);
	 
	 System.out.println(set);
	}

}