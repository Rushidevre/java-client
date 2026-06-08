package qns1;

	class Animal {
		void Sound() {
			System.out.println("sound");
		}
	}
	
	class Dog extends Animal {
		void bark() {
			System.out.println("1,2,3,.....");
		}
	}

public class Main {
	public static void main(String[] args) {
		Animal a = new Dog();
		a.Sound();
	}
}
	