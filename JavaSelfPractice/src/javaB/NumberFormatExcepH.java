package javaB;

public class NumberFormatExcepH {

	public static void main(String[] args) {
		
		String str = "abc";
		
		try {
			int num = Integer.parseInt(str);
			System.out.println(num);
		}
		catch(NumberFormatException e) {
			System.out.println("NumberFormat Exception");
		}

	}

}
