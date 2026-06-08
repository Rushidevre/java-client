package qns13;

	class Accountant {
		void calsal(double sal) {
			System.out.println(sal);
		}
		
		void calsal(double sal , double bonus) {
			System.out.println(sal + bonus);
		}
		
		 void calsal(double sal , double bonus , double tax) {
			System.out.println(sal + bonus - tax);

		}
		 
	}
public class Main {
	public static void main(String[] args) {
		Accountant accountant = new Accountant();
		accountant.calsal(100);
		accountant.calsal(100, 5);
		accountant.calsal(100, 5, 80);
		
	}

}
