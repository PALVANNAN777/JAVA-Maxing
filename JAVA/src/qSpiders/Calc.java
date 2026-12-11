package qSpiders;

public class Calc {
	void pay() {
		System.out.println("Payment Done");
	}
}


class UPI_Payment extends Calc{
	void pay() {
		System.out.println("Used Gpay. Payment Done...");
	}
}

class Credit_Payment extends Calc{
	void pay() {
		System.out.println("Used Master Card. Payment Done...");
	}
}

//public class Main {
//	public static void main(String[] args) {
//		UPI_Payment u = new UPI_Payment();
//		Credit_Payment c = new Credit_Payment();
//		
//		u.pay(); //Used Gpay. Payment Done...
//		
//		
//		c.pay();// Used Master Card. Payment Done...
//		
//		System.out.println();
//}
//}

