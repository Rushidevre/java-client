package qns5;

public class Main {
	public static void main(String[] args) {
		try {
			int a[]=new int[5];
			a[10]=10/0;
		}
		catch (ArithmeticException ae) {
			System.out.println(ae);
			System.out.println("ArithmeticException");
		}
		catch (ArrayIndexOutOfBoundsException are) {
			System.out.println(are);
			System.out.println("ArrayIndexOutOfBoundsException");
		}
		catch (Exception e) {
			System.out.println(e);
			System.out.println("Exception");
		}
	}

}
