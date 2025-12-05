package javaA;

class Employee{
	int id;
	String name;
	public void printDetails() {
		System.out.println("My id is "+id);
		System.out.println("My name is "+ name);
	}
}

public class CustomClass {

	public static void main(String[] args) {
		System.out.println("This is our custom class");
		Employee harry = new Employee(); // Instantiating a new Employee Object
		Employee john = new Employee();  // Instantiating a new Employee Object
		
		// Setting Attributes for harry
		harry.id=12;
		harry.name="CodeWithHarry";
		
		// Setting Attributes for john
		john.id=17;
		john.name="John";
		
		
		// Printing Attributes
    	// System.out.println(harry.id);
    	// System.out.println(harry.name);
		harry.printDetails();
		john.printDetails();

	}

}
