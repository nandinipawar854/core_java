package streamAPI;

public class innerclass {

	public static void main(String[] args) {
		
		I_run fun=new I_run() {
			public void run()                                                                                          
			{
			System.out.println("method overidden");	
			}
	};
	fun.run();
	}
};
interface I_run{
	void run();
}

