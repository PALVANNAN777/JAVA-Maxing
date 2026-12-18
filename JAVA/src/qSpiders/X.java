package qSpiders;

interface X {
	void drive();
}

interface Y {
	void check();
}

class Z implements X, Y{
	public void drive() {
		System.out.println("Diriving");
	}
	public void check() {
		System.out.println("Checking");
	}
}
