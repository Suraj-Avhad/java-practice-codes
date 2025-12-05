package javaB;

public class Throw {
	
	public static void setAge(int age) {
		if(age<0) {
			throw new IllegalArgumentException("Age can not be negative");
		}
	}

	public static void main(String[] args) {
		try {
		setAge(-5);
		}
		catch(IllegalArgumentException e) {
			System.out.println("IllegalArgumentException");
		}

	}

}
