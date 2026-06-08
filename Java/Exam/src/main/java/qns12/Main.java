package qns12;

class Emp{
	int Id;
	static String Name = "rushi";
	static int Sal = 100;
	String Address;
	
	static void empInfo() {
		System.out.println("static import");
		System.out.println(Name);
		System.out.println(Sal);
	}
	public Emp(int id, String address) {
		super();
		Id = id;
		Address = address;
	}
	@Override
	public String toString() {
		return "Emp [Id=" + Id + ", Address=" + Address + "]";
	}
	
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp(1, "bov");
		Emp.empInfo();
		System.out.println(emp.Address);
		System.out.println(emp.Id);
	}

}

