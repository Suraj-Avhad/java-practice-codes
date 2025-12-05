package javaB;

public class NullPointerExcepH {

	public static void main(String[] args) {
		
		String str = null;
		
		try {
			System.out.println(str.length());
		}
		catch(NullPointerException e) {
			System.out.println("NullPointer Exception");
		}

	}

}
