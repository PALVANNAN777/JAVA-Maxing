package qSpiders;
//Main Method to run Progs.

public class Main {
		 public static void main(String[] args) throws InterruptedException {
			 	System.out.println("Start main");
			 	display();
			 	System.out.println("Start end");
			}
		 
		 public static void display() throws InterruptedException {
			 System.out.println("display main") ;
			 check();
			 System.out.println("display end");
		 }
		 
		 public static void check() throws InterruptedException {
			 System.out.println("check main");
			 Thread.sleep(5000);
			 System.out.println("check end");
		 }
		 
		 
}