package streamAPI;

public class lambda {

	public static void main(String[] args) {
	I_walk w=( i, j)->{
	System.out.println(i+j);
	
	};
	w.run(10,20);
	}

}
 interface I_walk{

	void run(int i,int j);
	
}