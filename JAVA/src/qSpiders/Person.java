package qSpiders;

public class Person {
	private String name;
	private int age;
	private Phone1 p;
	
	Person(String name, int age){
		this.name = name;
		this.age = age;
		
	}
	
	public String getName() {
		System.out.println("--Name Returned--");
		return this.name;
}
	public void setName(String name) {
		this.name = name;
	}
	
	public int getAge() {
		System.out.println("--Age Returned--");
		return this.age;
}
	public void setAge(int age) {
		System.out.println("--Age Updated--");
		this.age = age;
	}
	public Phone1 getPhone1() {
		return this.p;
	}
	
	void  GettingPhone1(String brand, int price,int battery) {
		p = new Phone1(brand, price, battery);
	}
}

class Phone1{
	String brand;
	int price;
	Battery1 b;
	Phone1(String brand, int price,int power){
		this.brand = brand;
		this.price = price;
		b = new Battery1(power);
	}
}


class Battery1{
	int power;
	Battery1(int power){
		this.power = power;
	}
}

class Employee1 extends Person{
	int eid;
	double salary;
	Employee1(String name,int age ,int eid, double salary){
		super(name,age);
		this.eid = eid; 
		this.salary =  salary;
	}
}



//public class Main {
//	public static void main(String[] args) {
//		Person p = new Person("Pal",20);
//		System.out.println(p.getName());
//	}
//}



