package qSpiders;

public class Shape {
	String color; 
	Shape(String color){
		this.color = color;
	}

}

class Triangle extends Shape{
	double base; 
	double height; 
	Triangle(String color,double base, double height){
		super("green");
		this.base = base;
		this.height = height;
	}
}

