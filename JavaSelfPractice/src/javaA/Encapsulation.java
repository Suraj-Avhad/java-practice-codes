package javaA;

class Emp{
	private int empid;

	public int getEmpid() {
		return empid;
	}

	public void setEmpid(int empid) {
		this.empid = empid;
	}
	
}

public class Encapsulation {

	public static void main(String[] args) {
		Emp e = new Emp();
		e.setEmpid(101);
		System.out.println(e.getEmpid());

	}

}
