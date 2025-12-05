package javaB;

public class ArrayIndexOutOfBoundExcepH {

	public static void main(String[] args) {
		
		int marks[] = {90, 31, 93};
		
		try {
			System.out.println(marks[3]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("ArrayIndexOutOfBounds Exception");
		}

	}

}
