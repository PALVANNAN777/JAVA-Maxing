package qSpiders;
//
//interface Demo{
//	void drive();
//}
//
//interface Sample{
//	void check();
//}
//
//interface Wish extends Demo, Sample {
//@Override
//default void check() {
//	System.out.println("Checking");
//}
//}

//interface Wish{
//	
//}
//
//class Wish2 implements Wish{
//	int a = 234234;
//	
//}

abstract class Wish{
	abstract void drive();
}
class Wish2 extends Wish{
void drive() {
	System.out.println("I wish for peace");
}
	
}


//
//class Ref implements Wish{
//	 public static void main(String[] args) {
//		Wish w = new Wish2();
//		System.out.println(((Wish2)w).a); //Downcasting
//		System.out.println(w);
//	}
//}





