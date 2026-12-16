package list_interface;

import java.util.LinkedList;


public class Second {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<Integer>list=new LinkedList<Integer>();
		list.add(12);
		list.add(2);
		list.add(22);
		list.add(15);
		list.add(2);
		list.add(102);
		
		System.out.println(list);
		System.out.println(list.size());
		System.out.println(list.get(0));
		
		System.out.println(list.contains(22));
		System.out.println(list);

	}

}
