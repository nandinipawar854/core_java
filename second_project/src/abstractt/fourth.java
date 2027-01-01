package abstractt;

public class fourth {

	public static void main(String[] args) {
		

			
				Mobile m=new Mobile();
				
				UPI p=new PhonePay();
				m.downoloadapp(p);
				
			}

		}
		 abstract class UPI{
			 String rbi="pm";
			 
			 public abstract void showbalance();
		 }
		 class PhonePay extends UPI{
			 public void showbalance() {
				 System.out.println("acount balance is :"+678920);
			 }
		 }
		 class GooglePay extends UPI{
			 public void showbalance() {
				 System.out.println("***");
			 }
		 }
		 class Mobile{
			 public void downoloadapp(UPI u) {
				 u.showbalance();
			 }
		 

	}


