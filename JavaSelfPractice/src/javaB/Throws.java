package javaB;

public class Throws {

	public static void main(String[] args) {
		try {
		divide(10,0);
		}
		catch(ArithmeticException e) {
			System.out.println("Arithmetic Exception");
		}

	}
	
	public static void divide(int a, int b) throws ArithmeticException {
		int result = a/b;
		System.out.println(result);
	}

}
	