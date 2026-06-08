package qns16pack2;
import qns16pack1.*;

public class D {
	public static void main(String[] args) {
		A a = new A();
		System.out.println(a.A);
	}

}

class E {
	public static void main(String[] args) {
		A a = new A();
		System.out.println(a.A);
		
	}
}

class F extends qns16pack1.A {
	public static void main(String[] args) {
		F f = new F();
		System.out.println(f.A);
		System.out.println(f.C);
	}
}