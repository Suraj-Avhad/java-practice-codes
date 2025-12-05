package javaB;

public class FinallyBlock {

	public static void main(String[] args) {
		try {
			int a = 10;
			int b = 0;
			int result = a/b;
			System.out.println(result);
		}
		
		catch(ArithmeticException e) {
			System.out.println("Arithmetic Exception: "+ e);
		}
		
		finally {
			System.out.println("I am in finally block");
		}
		

	}

}

// Note:
// 1) Finally block always executed whether the exception is handled or not
// 2) It is typically used for clean-up operations, like closing files, 
//    database connections, or releasing resources.
	
