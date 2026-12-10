package qSpiders;

public class A {
	int a;
	String b;
	public static void display() {
		System.out.println("Parent Class");
	}
}

class B extends A {
	double c;
	public static void display() {
		System.out.println("Child Class");
	}
}

//public class Main {
//	public static void main(String[] args) {
//		B b = new B();
//		b.display();
//}
//}

//Child Class