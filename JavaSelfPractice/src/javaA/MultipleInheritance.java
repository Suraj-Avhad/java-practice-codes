package javaA;

interface T1{
	void show();
}

interface T2{
	void display();
}

public class MultipleInheritance implements T1, T2 {
	
	public void show() {
		System.out.println("1");
	}
	
	public void display() {
		System.out.println("2");
	}

	public static void main(String[] args) {
		MultipleInheritance mi = new MultipleInheritance();
		mi.show();
		mi.display();

	}

}
