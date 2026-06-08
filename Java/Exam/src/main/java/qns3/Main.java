package qns3;

class Hobbies {
	String hobby1;
	String hobby2;

	public Hobbies(String hobby1, String hobby2) {
		this.hobby1 = hobby1;
		this.hobby2 = hobby2;
	}

	@Override
	public String toString() {
		return "Hobbies [hobby1=" + hobby1 + ", hobby2=" + hobby2 + "]";
	}

}

class Address {
	String cityname;
	String areaname;

	public Address(String cityname, String areaname) {
		this.cityname = cityname;
		this.areaname = areaname;
	}

	@Override
	public String toString() {
		return "Address [cityname=" + cityname + ", areaname=" + areaname + "]";
	}
}

class Emp {
	int id;
	String name;
	Hobbies hobbies;
	Address address;

	public Emp(int id, String name, Hobbies hobbies, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.hobbies = hobbies;
		this.address = address;
	}

	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", hobbies=" + hobbies + ", address=" + address + "]";
	}

}

public class Main {
	public static void main(String[] args) {
		Hobbies hobbies = new Hobbies("football", "gaming");
		Address address = new Address("mumbai", "borivali");
		Emp emp = new Emp(1, "rushi", hobbies, address);
		System.out.println(emp);
		System.out.println(emp.hobbies.hobby1);
	}

}
