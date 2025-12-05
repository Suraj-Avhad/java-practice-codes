package javaA;

class Test{
	int i;
	void setValue(int i) {
		this.i=i;
	}
	void show() {
		System.out.println(i);
	}
}

public class ThisKeyword {

	public static void main(String[] args) {
		Test t = new Test();
		t.setValue(10);
		t.show();

	}

}

// Defination: This keyword is the reference variable that refers to the current object.