package qns8;

import java.util.Objects;

class Emp implements Cloneable{
	int id;
	String name;
	public Emp(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Emp other = (Emp) obj;
		return id == other.id && Objects.equals(name, other.name);
	}
	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		super.finalize();
	}
	}

public class Main {
	public static void main(String[] args) throws CloneNotSupportedException {
		int id=9;
		Integer integer=new Integer(id);
		int id2=integer;
		System.out.println(integer);
		System.out.println(id2);
		Emp emp=new Emp(1, "rushi");
		Emp emp2=new Emp(1, "xyz");
		System.out.println(emp.equals(emp2));
		Main main=new Main();
		System.out.println(main.getClass());
		Emp empclone=(Emp) emp.clone();
		System.out.println(empclone);
		emp2=null;
		System.gc();
		
	}

}
