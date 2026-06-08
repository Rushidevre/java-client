package qns15;

class Emp {
	String name;
	int id;
	double salary;
	String address;
	String dept;

	public Emp(String name, int id, double salary, String address, String dept) {
		this.name = name;
		this.id = id;
		this.salary = salary;
		this.address = address;
		this.dept = dept;
	}

	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", salary=" + salary + ", address=" + address + ", dept=" + dept
				+ "]";
	}

}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp("rushi", 1, 1000, "borivali", "NA");
		Emp emp2 = new Emp("xyz", 2, 1400, "andheri", "Accountant");
		System.out.println(emp);
		System.out.println(emp2);
	}

}
