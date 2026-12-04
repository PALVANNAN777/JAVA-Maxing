package qSpiders;

public class EarlyInstantiation {
public static void main(String[] args) {
	Phone p = new Phone("Vivo",25);
	System.out.println(p.brand);
	System.out.println(p.b.power);
}
}

class Battery{
	int power;
	Battery(int power){
	this.power=power;
	}
}
class Phone{
	String brand;
	int camera; 
	Battery b;
	Phone(String brand, int camera){
		this.brand = brand;
		this.camera = camera;
		b = new Battery(5000);
	}
}
