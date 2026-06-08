package qns19;

public class Main {
    public static void main(String[] args) {

        final int x = 10;

        // x = 20;  

        System.out.println(x);
    }
}

class Parent {

    final void show() {
        System.out.println("final method");
    }
}

class Child extends Parent {

    // void show() { }   
}

final class Parent {
}

  // error