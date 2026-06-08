package qns16pack1;

public class A {
	public int A = 10;
	private int B = 20;
	protected int C = 30;
	int D = 40;
	
	public class Main{
		public static void main(String[] args) {
			A a = new A();
			System.out.println(a.A);
			System.out.println(a.B);
			System.out.println(a.C);
			System.out.println(a.D);
		}
	}

}

class B {
	public static void main(String[] args) {
		A a = new A();
		System.out.println(a.A);
		System.out.println(a.C);
		System.out.println(a.D);
	}
}

class C extends A {
	public static void main(String[] args) {
		C c = new C();
		System.out.println(c.A);
		System.out.println(c.C);
		System.out.println(c.D);
	}
}
