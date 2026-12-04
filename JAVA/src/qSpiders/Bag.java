package qSpiders;
//Lazy Instantiation 
 class Bag {
	String brand;
	int price;
	Book b;
	Bag(String brand, int price){
		this.brand = brand;
		this.price = price;
	}
	public void getBooks(String title,String author) {
		b = new Book(title,author);
	}
}
class Book{
	String title;
	String author;
	Book(String title , String author){
		this.title = title;
		this.author = author;
	}
}
