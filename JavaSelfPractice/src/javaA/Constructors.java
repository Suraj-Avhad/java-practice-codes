package javaA;

class Student{
	private int id;
	private String name;
	
//  User-Defined Constructor
	
//	public Student(){
//		id = 50;
//		name = "Suraj";
//	}
	
//  Parameterised Constructor	
	
	public Student(String myName, int Id) {
		id = Id;
		name = myName;
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
}

public class Constructors {

	public static void main(String[] args) {
		Student harry = new Student("Suraj", 10);
		System.out.println(harry.getId());
		System.out.println(harry.getName());
		

	}

}
