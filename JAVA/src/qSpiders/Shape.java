package qSpiders;

public class Shape {
	String color;
//    Shape(String color) {
//        this.color = color;
//    }
}

class Triangle extends Shape{
	double base; 
	double height; 
//	public Triangle(String color, double base, double height) {
//		super(color);
//		this.base = base;
//		this.height = height;
//	}
}

class Square extends Shape {
	double side;
//	Square(String color,double side){
//		super(color);
//		this.side = side;
//	}
}

class Scalar extends Triangle{
	double sides;
//	Circle(String color,double radius){
//		super(color);
//		this.radius = radius;
//	}
}

class Sample{
	public static void main(String[] args) {
		Convert(new Square());
	}
	
	public static void Convert(Shape s) {
		System.out.println("Variable s is upCasted");
		
		if(s instanceof Triangle) {
			Triangle t1 = (Triangle) s;
			System.out.println("Downcasted to Triangle");
			System.out.println(t1.base);
		}
		else if(s instanceof Square) {
			Square s1 = (Square) s;
			System.out.println("Downcasted to Square");
		}
		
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
