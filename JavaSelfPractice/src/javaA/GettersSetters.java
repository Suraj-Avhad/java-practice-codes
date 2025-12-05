package javaA;

class MyEmployee{
	private int id;
	private String name;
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

public class GettersSetters {

	public static void main(String[] args) {
		MyEmployee harry = new MyEmployee();
		harry.setName("CodeWithHarry");
		System.out.println(harry.getName());
		harry.setId(10);
		System.out.println(harry.getId());

	}

}
