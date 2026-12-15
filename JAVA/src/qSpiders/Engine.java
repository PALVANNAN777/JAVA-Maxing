package qSpiders;
import java.util.Objects;

public class Engine {
	private int hp ;
	public void setHp(int hp) {
		this.hp=hp;
	}
	public String getHp() {
		return "Engie hp: "+hp;
	}
	
	public boolean equals(Object o) {
		if(o instanceof Engine) {
			Engine e = (Engine)o;
			return this.hp == e.hp;
		}
		return false;
	}
}

class Car{
	private double price;
	private String brand;
	Engine e;
	public void setPrice(int price) {
		this.price = price;
	}
	public double getPrice() {
		return price;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getBrand() {
		return brand;
	}
	
	
	
	public String toString() {
		return brand+" "+price+" "+e;
	}//e.toString() is called here
	
	public boolean equals(Object o) {
		if(o instanceof Car) {
			Car c = (Car) o;
			return this.brand==c.brand && this.price==c.price && this.e.equals(c.e);
		}
		return false;
	}
	
	public int hashCode() {
		return Objects.hash(brand,price,e);
	}
}
