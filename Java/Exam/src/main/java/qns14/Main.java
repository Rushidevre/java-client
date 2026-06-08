package qns14;

	class Emp{
		int Id;
		String Name ;
		int Sal;
		String Address;
		
		

		public Emp(int id, String name, int sal, String address) {
			super();
			Id = id;
			Name = name;
			Sal = sal;
			Address = address;
		}
		
		@Override
		public String toString() {
			return "Emp [Id=" + Id + ", Name=" + Name + ", Sal=" + Sal + ", Address=" + Address + "]";
		}
	}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp(1, "rushi", 5, "borivali");
		System.out.println(emp.Name);
	}

}
