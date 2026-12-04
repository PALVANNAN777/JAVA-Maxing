package qSpiders;
//Constructor Chaining 
public class Employee {
	static int total = 0;
	int salary = 1000;
	static {
		total += 0;
	}
	{
		salary += 100;
		total += 10;
	}
	Employee(){
		this(200);
		salary += 50;
	}
	Employee(int x){
		this(x, 300);
		salary += x;
	}
	Employee(int x,int y){
		salary += x + y;
		total++;
	}

}	
