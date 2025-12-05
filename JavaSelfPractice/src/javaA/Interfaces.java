package javaA;

interface I1{
	// All methods in interface is public abstract
	void show();
}

public class Interfaces implements I1{
	  public void show() {
		  System.out.println("1");
	  }

	public static void main(String[] args) {
		Interfaces s = new Interfaces();
		s.show();

	}

}

// Note: 1) Objects of interfaces and abstract classes cannot be created.
//       2) All methods in interface is public abstract
