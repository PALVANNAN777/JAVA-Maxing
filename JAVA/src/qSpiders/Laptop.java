package qSpiders;
//Early Instantiantion
public class Laptop {
	String brand;
	int price;
	int ram;
	CPU c;
	Laptop(String brand, int price , int ram , String cores, int hertz){
		this.brand = brand; 
		this.price = price; 
		this.ram = ram;
		c = new CPU(cores , hertz);
	}
}
class CPU{
	String cores; //= "Intel i5";
	int hertz; // = 120;
	CPU(String cores,int hertz){
		this.cores = cores;
		this.hertz = hertz;
	}

}
