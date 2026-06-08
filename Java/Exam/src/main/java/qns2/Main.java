package qns2;

class Outer {

    void display() {

        class Inner {
            void show() {
                System.out.println("local inner class");
            }
        }

        Inner obj = new Inner();
        obj.show();
    }
}

public class Main {
    public static void main(String[] args) {
        Outer o = new Outer();
        o.display();
    }
}