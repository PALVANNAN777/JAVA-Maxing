package qSpiders;

public class A {
	static String name;
	A(String name){
		this.name = name;
	}
}

class B extends A{
	int age;
	B(String name , int age){
		super(name);
		this.age = age;
	}
}
