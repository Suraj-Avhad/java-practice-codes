package javaB;

public class StringIndexOutOfBoundsExcepH {

	public static void main(String[] args) {
		String str = "Suraj";
		try {
			System.out.println(str.charAt(6));
		}
		catch(StringIndexOutOfBoundsException e) {
			System.out.println("StringIndexOutOfBounds Exception");
			
		}

	}

}
