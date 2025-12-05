package javaA;

class Suraj{
	int a = 10;
}

class Av extends Suraj{
	int a = 20;
	
	void show(int a) {
		System.out.println(a);
		System.out.println("Using this keyword: " + this.a);
		System.out.println("Using super keyword: "+ super.a);
	}
}

public class SuperKeyword {

	public static void main(String[] args) {
		Av ob1 = new Av();
		ob1.show(30);

	}

}

//Defination: Super keyword is the reference variable that refers to the parent class obj.
