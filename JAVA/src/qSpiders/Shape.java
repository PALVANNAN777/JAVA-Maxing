package qSpiders;

public class Shape {
	String color;
    Shape(String color) {
        this.color = color;
    }
}

class Triangle extends Shape{
	double base; 
	double height; 
	public Triangle(String color, double base, double height) {
		super(color);
		this.base = base;
		this.height = height;
	}
}

class Square extends Shape {
	double side;
	Square(String color,double side){
		super(color);
		this.side = side;
	}
}

class Circle extends Shape{
	double radius;
	Circle(String color,double radius){
		super(color);
		this.radius = radius;
	}
}


//Exectue Using the Main.java

//public class Main {
//	public static void main(String[] args) {
//		Square s = new Square("Red" , 4.5);
//		System.out.println(s.color);
//		//System.out.println(s.base); // CTE
//		System.out.println(s.side);
//	}
//}
//
