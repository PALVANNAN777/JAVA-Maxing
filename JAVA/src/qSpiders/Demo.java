package qSpiders;
//Used to run main methods
public class Demo {
public static void main(String[] args) {
//	Laptop l = new Laptop("Mac",100000,36,"Intel i5",120);
//	System.out.println(l.c.cores);
	Bag  B = new Bag("Puma",1500);
	System.out.println(B.brand);
//	System.out.println(B.b.title);
	B.getBooks("RDR","Author Morgan");
	System.out.println(B.b.title);
}
}