package abstractt;

public class second {


			public static void main(String[] args) {
				// TODO Auto-generated method stub

				Truck t1=new BharatBenz();
				t1.start("nandini");
				t1.stop(123);
				t1.run();
			}

		}
		abstract class Truck{
			
//			abstract method
			abstract public void start(String s);
			abstract public void stop(int  i);

//			concrete method 
			public void run() {
				System.out.println("running the truck");
			}
		}
		class BharatBenz extends Truck{
			public void start(String s) {
				System.out.println(s.toUpperCase());
			}
			public void stop(int i) {
				System.out.println(100+i);
			}
//			public void run() {
//				System.out.println("new run method");
//			}
		//	
		

	}


